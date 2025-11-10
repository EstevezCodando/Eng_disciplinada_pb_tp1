package org.example.plantas.domain.valueobjects;

import org.example.plantas.domain.exceptions.ErroValidacaoException;

public final class UmidadeRelativa {
    private final int valor;

    public UmidadeRelativa(int valor) {
        if (valor < 0 || valor > 100) {
            throw new ErroValidacaoException("Umidade (%) deve estar entre 0 e 100");
        }
        this.valor = valor;
    }

    public int valor() {
        return valor;
    }
}
