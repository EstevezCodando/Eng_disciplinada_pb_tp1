package org.example.plantas.domain.valueobjects;

import org.example.plantas.domain.exceptions.ErroValidacaoException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantidadeAguaMlTest {
    @Test
    void deveAceitarLimites() {
        assertDoesNotThrow(() -> new QuantidadeAguaMl(0));
        assertDoesNotThrow(() -> new QuantidadeAguaMl(5000));
    }
    @Test
    void deveRejeitarForaDosLimites() {
        assertThrows(ErroValidacaoException.class, () -> new QuantidadeAguaMl(-1));
        assertThrows(ErroValidacaoException.class, () -> new QuantidadeAguaMl(5001));
    }
}
