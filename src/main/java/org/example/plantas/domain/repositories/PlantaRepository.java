package org.example.plantas.domain.repositories;

import org.example.plantas.domain.entities.Planta;
import org.example.plantas.domain.valueobjects.PlantaId;

import java.util.List;
import java.util.Optional;

public interface PlantaRepository {
    Planta salvar(Planta planta);
    Planta atualizar(Planta planta);
    void remover(PlantaId id);
    Optional<Planta> buscarPorId(PlantaId id);
    List<Planta> listarTodos();
    boolean existeComNome(String nome);
}
