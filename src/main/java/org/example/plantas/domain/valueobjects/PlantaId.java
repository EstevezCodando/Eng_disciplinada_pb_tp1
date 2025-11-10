package org.example.plantas.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public final class PlantaId {
    private final UUID valor;

    public PlantaId(UUID valor) {
        this.valor = Objects.requireNonNull(valor, "id não pode ser nulo");
    }

    public static PlantaId novo() {
        return new PlantaId(UUID.randomUUID());
    }

    public UUID valor() {
        return valor;
    }
}
