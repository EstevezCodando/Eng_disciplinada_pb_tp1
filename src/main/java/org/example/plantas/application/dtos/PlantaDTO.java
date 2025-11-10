package org.example.plantas.application.dtos;

import org.example.plantas.domain.entities.Planta;
import org.example.plantas.domain.enums.TipoPlanta;

import java.util.UUID;

public record PlantaDTO(
        UUID id,
        String nome,
        TipoPlanta tipo,
        int quantidadeAguaMl,
        double temperaturaIdealC,
        int umidadeIdealPct
) {
    public static PlantaDTO from(Planta p) {
        return new PlantaDTO(
                p.id().valor(),
                p.nome(),
                p.tipo(),
                p.quantidadeAguaMl().valor(),
                p.temperaturaIdealC().valor(),
                p.umidadeIdealPct().valor()
        );
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %dmL, %.1f°C, %d%%",
                nome, tipo, quantidadeAguaMl, temperaturaIdealC, umidadeIdealPct);
    }
}
