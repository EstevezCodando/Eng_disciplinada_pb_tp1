package org.example.plantas.usecases;

import org.example.plantas.application.commands.ComandoAtualizarPlanta;
import org.example.plantas.application.commands.ComandoCriarPlanta;
import org.example.plantas.domain.enums.TipoPlanta;
import org.example.plantas.domain.exceptions.RecursoNaoEncontradoException;
import org.example.plantas.domain.exceptions.ViolacaoDeRegraException;
import org.example.plantas.infrastructure.repositories.InMemoryPlantaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CadastroPlantaServiceTest {

    private CadastroPlantaService cadastro;

    @BeforeEach
    void setup() {
        cadastro = new CadastroPlantaService(new InMemoryPlantaRepository());
    }

    @Test
    void deveCriarPlanta() {
        var dto = cadastro.criar(new ComandoCriarPlanta("Aloe", TipoPlanta.SUCULENTA, 100, 22, 40));
        assertEquals("Aloe", dto.nome());
    }

    @Test
    void naoDevePermitirNomesDuplicados() {
        cadastro.criar(new ComandoCriarPlanta("Aloe", TipoPlanta.SUCULENTA, 100, 22, 40));
        assertThrows(ViolacaoDeRegraException.class, () ->
                cadastro.criar(new ComandoCriarPlanta("Aloe", TipoPlanta.CACTO, 50, 25, 35)));
    }

    @Test
    void deveAtualizar() {
        var criado = cadastro.criar(new ComandoCriarPlanta("Aloe", TipoPlanta.SUCULENTA, 100, 22, 40));
        var atualizado = cadastro.atualizar(new ComandoAtualizarPlanta(
                criado.id(), Optional.of("Aloe Vera"), Optional.empty(), Optional.of(120),
                Optional.empty(), Optional.empty()));
        assertEquals(120, atualizado.quantidadeAguaMl());
        assertEquals("Aloe Vera", atualizado.nome());
    }

    @Test
    void removerInexistenteLanca() {
        assertThrows(RecursoNaoEncontradoException.class, () -> cadastro.remover(UUID.randomUUID()));
    }
}
