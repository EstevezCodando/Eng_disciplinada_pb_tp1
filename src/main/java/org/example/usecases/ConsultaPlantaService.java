package org.example.plantas.usecases;

import org.example.plantas.application.dtos.FiltroConsultaPlanta;
import org.example.plantas.application.dtos.PlantaDTO;
import org.example.plantas.domain.entities.Planta;
import org.example.plantas.domain.repositories.PlantaRepository;
import org.example.plantas.domain.valueobjects.PlantaId;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ConsultaPlantaService {

    private final PlantaRepository repo;

    public ConsultaPlantaService(PlantaRepository repo) {
        this.repo = repo;
    }

    public Optional<PlantaDTO> obterPorId(UUID id) {
        return repo.buscarPorId(new PlantaId(id)).map(PlantaDTO::from);
    }

    public List<PlantaDTO> listar(FiltroConsultaPlanta filtro) {
        return repo.listarTodos().stream()
                .filter(p -> filtro.tipo().map(t -> p.tipo() == t).orElse(true))
                .filter(p -> filtro.nomeContem().map(s -> p.nome().toLowerCase().contains(s.toLowerCase())).orElse(true))
                .sorted(Comparator.comparing(Planta::nome))
                .map(PlantaDTO::from)
                .toList();
    }
}
