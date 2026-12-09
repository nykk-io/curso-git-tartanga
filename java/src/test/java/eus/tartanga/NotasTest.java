package eus.tartanga;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class NotasTest {

    @Test
    void mediaConDecimales() {
        assertEquals(6.0, Notas.media(5.5, 6.5), 0.001);
    }

    @Test
    void sinNotasLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> Notas.media());
    }

    @Test
    void unCincoEstaAprobado() {
        assertTrue(Notas.aprobado(5.0));
    }

    @Test
    void unSieteEsNotable() {
        assertEquals("Notable", Notas.calificacion(7.0));
    }
}
