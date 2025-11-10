package org.example.plantas.domain.valueobjects;

import org.example.plantas.domain.exceptions.ErroValidacaoException;

public final class QuantidadeAguaMl {
    private final int valor;

    public QuantidadeAguaMl(int valor) {
        if (valor < 0 || valor > 5000) {
            throw new ErroValidacaoException("Água (mL) deve estar entre 0 e 5000");
        }
        this.valor = valor;
    }

    public int valor() {
        return valor;
    }
}
