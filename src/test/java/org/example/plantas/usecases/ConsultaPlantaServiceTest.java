package org.example.plantas.usecases;

import org.example.plantas.application.dtos.FiltroConsultaPlanta;
import org.example.plantas.application.dtos.PlantaDTO;
import org.example.plantas.application.commands.ComandoCriarPlanta;
import org.example.plantas.domain.enums.TipoPlanta;
import org.example.plantas.infrastructure.repositories.InMemoryPlantaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ConsultaPlantaServiceTest {

    private CadastroPlantaService cadastro;
    private ConsultaPlantaService consulta;

    @BeforeEach
    void setup() {
        var repo = new InMemoryPlantaRepository();
        cadastro = new CadastroPlantaService(repo);
        consulta = new ConsultaPlantaService(repo);
        cadastro.criar(new ComandoCriarPlanta("Aloe", TipoPlanta.SUCULENTA, 100, 22, 40));
        cadastro.criar(new ComandoCriarPlanta("Cacto Bola", TipoPlanta.CACTO, 20, 28, 30));
    }

    @Test
    void listarPorTipo() {
        var filtro = new FiltroConsultaPlanta(Optional.of(TipoPlanta.CACTO), Optional.empty());
        List<PlantaDTO> lista = consulta.listar(filtro);
        assertEquals(1, lista.size());
        assertEquals("Cacto Bola", lista.get(0).nome());
    }
}
