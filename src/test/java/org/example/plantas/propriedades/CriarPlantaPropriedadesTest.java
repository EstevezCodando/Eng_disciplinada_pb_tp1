package org.example.plantas.propriedades;

import net.jqwik.api.*;
import net.jqwik.api.constraints.*;
import org.example.plantas.application.commands.ComandoCriarPlanta;
import org.example.plantas.domain.enums.TipoPlanta;
import org.example.plantas.infrastructure.repositories.InMemoryPlantaRepository;
import org.example.plantas.usecases.CadastroPlantaService;
import org.junit.jupiter.api.Assertions;

class CriarPlantaPropriedadesTest {

    @Provide
    Arbitrary<TipoPlanta> tipos() {
        return Arbitraries.of(TipoPlanta.values());
    }

    @Property(tries = 100)
    void criarSemprePersisteQuandoDadosValidos(
            @ForAll @AlphaChars @StringLength(min = 1, max = 20) String nome,
            @ForAll("tipos") TipoPlanta tipo,
            @ForAll @IntRange(min = 0, max = 5000) int agua,
            @ForAll @DoubleRange(min = -20.0, max = 60.0) double temp,
            @ForAll @IntRange(min = 0, max = 100) int umid
    ) {
        var repo = new InMemoryPlantaRepository();
        var cadastro = new CadastroPlantaService(repo);

        var dto = cadastro.criar(new ComandoCriarPlanta(nome, tipo, agua, temp, umid));
        boolean existe = repo.listarTodos().stream().anyMatch(p -> p.id().valor().equals(dto.id()));
        Assertions.assertTrue(existe);
    }

    @Property(tries = 25)
    void nomesDuplicadosDevemSerRejeitados(@ForAll("tipos") TipoPlanta tipo) {
        var repo = new InMemoryPlantaRepository();
        var cadastro = new CadastroPlantaService(repo);
        cadastro.criar(new ComandoCriarPlanta("Duplicado", tipo, 100, 20, 50));
        Assertions.assertThrows(RuntimeException.class, () ->
                cadastro.criar(new ComandoCriarPlanta("Duplicado", tipo, 100, 20, 50)));
    }
}
