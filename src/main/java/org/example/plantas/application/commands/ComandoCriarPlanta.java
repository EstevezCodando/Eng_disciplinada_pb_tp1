package org.example.plantas.application.commands;

import org.example.plantas.domain.enums.TipoPlanta;

public record ComandoCriarPlanta(
        String nome,
        TipoPlanta tipo,
        int quantidadeAguaMl,
        double temperaturaIdealC,
        int umidadeIdealPct
) {}
