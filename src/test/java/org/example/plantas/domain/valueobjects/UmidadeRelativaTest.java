package org.example.plantas.domain.valueobjects;

import org.example.plantas.domain.exceptions.ErroValidacaoException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UmidadeRelativaTest {
    @Test
    void deveAceitarLimites() {
        assertDoesNotThrow(() -> new UmidadeRelativa(0));
        assertDoesNotThrow(() -> new UmidadeRelativa(100));
    }
    @Test
    void deveRejeitarForaDosLimites() {
        assertThrows(ErroValidacaoException.class, () -> new UmidadeRelativa(-1));
        assertThrows(ErroValidacaoException.class, () -> new UmidadeRelativa(101));
    }
}
