package org.example.plantas.domain.valueobjects;

import org.example.plantas.domain.exceptions.ErroValidacaoException;

public final class TemperaturaC {
    private final double valor;

    public TemperaturaC(double valor) {
        if (valor < -20.0 || valor > 60.0) {
            throw new ErroValidacaoException("Temperatura (°C) deve estar entre -20 e 60");
        }
        this.valor = valor;
    }

    public double valor() {
        return valor;
    }
}
