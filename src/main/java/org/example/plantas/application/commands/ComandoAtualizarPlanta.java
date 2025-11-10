package org.example.plantas.application.commands;

import org.example.plantas.domain.enums.TipoPlanta;

import java.util.Optional;
import java.util.UUID;

public record ComandoAtualizarPlanta(
        UUID id,
        Optional<String> nome,
        Optional<TipoPlanta> tipo,
        Optional<Integer> quantidadeAguaMl,
        Optional<Double> temperaturaIdealC,
        Optional<Integer> umidadeIdealPct
) {}
