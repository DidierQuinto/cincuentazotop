package com.cincuentazo.modelo;

import com.cincuentazo.excepciones.CantidadJugadoresInvalidaException;
import com.cincuentazo.excepciones.JugadaInvalidaException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Pruebas de las reglas de la partida. */
class JuegoTest {

    private static final Carta DIEZ = new Carta(Valor.DIEZ, Palo.PICAS);
    private static final Carta OCHO = new Carta(Valor.OCHO, Palo.PICAS);

    /** Humano con dieces, máquina con ochos y un 10 en la mesa. */
    private Mazo mazoPreparado(Carta... robos) {
        List<Carta> cartas = new ArrayList<>();
        cartas.addAll(Collections.nCopies(4, DIEZ));
        cartas.addAll(Collections.nCopies(4, OCHO));
        cartas.add(DIEZ);
        cartas.addAll(List.of(robos));
        return new Mazo(cartas);
    }

    private void turno(Juego juego, Carta carta) throws JugadaInvalidaException {
        juego.jugar(new Jugada(carta, carta.valor().getPuntos().get(0)));
        juego.robar();
    }

    @Test
    void repartoInicial() {
        Juego juego = new Juego(3);
        juego.getJugadores().forEach(j -> assertEquals(4, j.getMano().size()));
        assertEquals(52 - 16 - 1, juego.getCartasEnMazo());
    }

    @Test
    void cantidadDeMaquinasInvalida() {
        assertThrows(CantidadJugadoresInvalidaException.class, () -> new Juego(0));
        assertThrows(CantidadJugadoresInvalidaException.class, () -> new Juego(4));
    }

    @Test
    void noSePuedeRobarAntesDeJugar() {
        Juego juego = new Juego(1);
        assertThrows(IllegalStateException.class, juego::robar);
    }

    @Test
    void eliminaAlQueNoPuedeJugarYDeclaraGanador() throws JugadaInvalidaException {
        Juego juego = new Juego(1, mazoPreparado(DIEZ, OCHO, DIEZ, OCHO));
        turno(juego, DIEZ); // 20
        turno(juego, OCHO); // 28
        turno(juego, DIEZ); // 38
        assertNull(juego.getGanador());
        turno(juego, OCHO); // 46: el humano solo tiene dieces

        assertTrue(juego.getJugadores().get(0).estaEliminado());
        assertEquals(Fase.TERMINADO, juego.getFase());
        assertEquals("Máquina 1", juego.getGanador().getNombre());
        assertEquals(4, juego.getCartasEnMazo()); // cartas del eliminado
    }

    @Test
    void reciclaLaMesaCuandoSeAcabaElMazo() throws JugadaInvalidaException {
        Juego juego = new Juego(1, mazoPreparado()); // sin cartas para robar
        turno(juego, DIEZ);

        assertEquals(20, juego.getMesa().getSuma());
        assertEquals(DIEZ, juego.getMesa().getUltimaCarta());
        assertEquals(4, juego.getJugadores().get(0).getMano().size());
        assertEquals(0, juego.getCartasEnMazo());
    }
}
