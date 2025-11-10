package org.example.plantas.application.dtos;

import org.example.plantas.domain.enums.TipoPlanta;

import java.util.Optional;

public record FiltroConsultaPlanta(
        Optional<TipoPlanta> tipo,
        Optional<String> nomeContem
) {}
