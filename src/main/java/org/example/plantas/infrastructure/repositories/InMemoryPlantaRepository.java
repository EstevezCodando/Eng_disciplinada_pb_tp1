package org.example.plantas.infrastructure.repositories;

import org.example.plantas.domain.entities.Planta;
import org.example.plantas.domain.repositories.PlantaRepository;
import org.example.plantas.domain.valueobjects.PlantaId;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryPlantaRepository implements PlantaRepository {

    private final Map<UUID, Planta> banco = new ConcurrentHashMap<>();

    @Override
    public Planta salvar(Planta planta) {
        banco.put(planta.id().valor(), planta);
        return planta;
    }

    @Override
    public Planta atualizar(Planta planta) {
        banco.put(planta.id().valor(), planta);
        return planta;
    }

    @Override
    public void remover(PlantaId id) {
        banco.remove(id.valor());
    }

    @Override
    public Optional<Planta> buscarPorId(PlantaId id) {
        return Optional.ofNullable(banco.get(id.valor()));
    }

    @Override
    public List<Planta> listarTodos() {
        return new ArrayList<>(banco.values());
    }

    @Override
    public boolean existeComNome(String nome) {
        return banco.values().stream().anyMatch(p -> p.nome().equalsIgnoreCase(nome));
    }
}
