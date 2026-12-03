package com.cincuentazo.modelo;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Pruebas de los puntos de cada carta. */
class CartaTest {

    private Carta carta(Valor valor) {
        return new Carta(valor, Palo.PICAS);
    }

    @Test
    void nueveNoSumaYFigurasRestanDiez() {
        assertEquals(List.of(0), carta(Valor.NUEVE).puntosValidos(50));
        assertEquals(List.of(-10), carta(Valor.J).puntosValidos(50));
        assertEquals(List.of(-10), carta(Valor.Q).puntosValidos(50));
        assertEquals(List.of(-10), carta(Valor.K).puntosValidos(50));
    }

    @Test
    void asOfreceSoloLosValoresQueNoPasanDeCincuenta() {
        assertEquals(List.of(1, 10), carta(Valor.AS).puntosValidos(40));
        assertEquals(List.of(1), carta(Valor.AS).puntosValidos(41));
        assertEquals(List.of(), carta(Valor.AS).puntosValidos(50));
    }

    @Test
    void sePuedeLlegarACincuentaPeroNoPasar() {
        assertTrue(carta(Valor.CINCO).esJugable(45));
        assertFalse(carta(Valor.CINCO).esJugable(46));
    }
}
