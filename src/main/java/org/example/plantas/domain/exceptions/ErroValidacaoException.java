package org.example.plantas.domain.exceptions;

public class ErroValidacaoException extends RuntimeException {
    public ErroValidacaoException(String message) {
        super(message);
    }
}
