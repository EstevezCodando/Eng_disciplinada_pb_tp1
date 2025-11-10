package org.example.plantas.domain.valueobjects;

import org.example.plantas.domain.exceptions.ErroValidacaoException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperaturaCTest {
    @Test
    void deveAceitarLimites() {
        assertDoesNotThrow(() -> new TemperaturaC(-20));
        assertDoesNotThrow(() -> new TemperaturaC(60));
    }
    @Test
    void deveRejeitarForaDosLimites() {
        assertThrows(ErroValidacaoException.class, () -> new TemperaturaC(-20.1));
        assertThrows(ErroValidacaoException.class, () -> new TemperaturaC(60.1));
    }
}
