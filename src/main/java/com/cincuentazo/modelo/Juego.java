package com.cincuentazo.modelo;

import com.cincuentazo.excepciones.CantidadJugadoresInvalidaException;
import com.cincuentazo.excepciones.JugadaInvalidaException;
import com.cincuentazo.excepciones.MazoVacioException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Reglas de Cincuentazo: reparto, turnos, eliminaciones y ganador.
 * No depende de JavaFX.
 */
public class Juego {

    private static final int CARTAS_POR_MANO = 4;

    private final List<Jugador> jugadores = new ArrayList<>();
    private final Mazo mazo;
    private final Mesa mesa = new Mesa();
    private int turno;
    private Fase fase = Fase.JUGAR;

    /**
     * Prepara una partida con un mazo barajado.
     *
     * @param maquinas cantidad de jugadores máquina (1 a 3)
     */
    public Juego(int maquinas) {
        this(maquinas, Mazo.nuevoBarajado());
    }

    /**
     * Prepara una partida con un mazo específico (útil en pruebas).
     *
     * @param maquinas cantidad de jugadores máquina (1 a 3)
     * @param mazo     mazo a usar
     * @throws CantidadJugadoresInvalidaException si la cantidad está fuera de rango
     */
    public Juego(int maquinas, Mazo mazo) {
        if (maquinas < 1 || maquinas > 3) {
            throw new CantidadJugadoresInvalidaException(maquinas);
        }
        this.mazo = mazo;
        jugadores.add(new JugadorHumano());
        for (int i = 1; i <= maquinas; i++) {
            jugadores.add(new JugadorMaquina(i));
        }
        repartir();
    }

    private void repartir() {
        for (Jugador jugador : jugadores) {
            for (int i = 0; i < CARTAS_POR_MANO; i++) {
                jugador.recibir(robarDelMazo());
            }
        }
        mesa.colocarInicial(robarDelMazo());
    }

    /**
     * El jugador en turno pone una carta en la mesa.
     *
     * @param jugada carta y puntos
     * @throws JugadaInvalidaException si no tiene la carta o se pasa de 50
     * @throws IllegalStateException   si no es momento de jugar
     */
    public void jugar(Jugada jugada) throws JugadaInvalidaException {
        exigirFase(Fase.JUGAR);
        Jugador actual = getJugadorActual();
        if (!actual.getMano().contains(jugada.carta())) {
            throw new JugadaInvalidaException("Esa carta no está en la mano");
        }
        mesa.colocar(jugada);
        actual.descartar(jugada.carta());
        fase = Fase.ROBAR;
    }

    /**
     * El jugador en turno roba una carta y el turno pasa al siguiente.
     *
     * @return los jugadores eliminados al cambiar de turno
     * @throws IllegalStateException si no es momento de robar
     */
    public List<Jugador> robar() {
        exigirFase(Fase.ROBAR);
        getJugadorActual().recibir(robarDelMazo());
        return pasarTurno();
    }

    /** Avanza hasta un jugador que pueda jugar, eliminando a los que no puedan. */
    private List<Jugador> pasarTurno() {
        List<Jugador> eliminados = new ArrayList<>();
        avanzar();
        while (quedanVarios() && !getJugadorActual().puedeJugar(mesa.getSuma())) {
            Jugador sinJugada = getJugadorActual();
            mazo.agregarAlFinal(sinJugada.eliminar());
            eliminados.add(sinJugada);
            avanzar();
        }
        fase = quedanVarios() ? Fase.JUGAR : Fase.TERMINADO;
        return eliminados;
    }

    private void avanzar() {
        do {
            turno = (turno + 1) % jugadores.size();
        } while (jugadores.get(turno).estaEliminado());
    }

    private boolean quedanVarios() {
        return jugadores.stream().filter(j -> !j.estaEliminado()).count() > 1;
    }

    /** Roba una carta; si el mazo está vacío, recicla la mesa. */
    private Carta robarDelMazo() {
        try {
            return mazo.tomar();
        } catch (MazoVacioException vacio) {
            List<Carta> recicladas = mesa.retirarTodasMenosUltima();
            Collections.shuffle(recicladas);
            mazo.agregarAlFinal(recicladas);
            try {
                return mazo.tomar();
            } catch (MazoVacioException sinCartas) {
                throw new IllegalStateException("No hay cartas para reciclar", sinCartas);
            }
        }
    }

    private void exigirFase(Fase esperada) {
        if (fase != esperada) {
            throw new IllegalStateException("Acción no permitida en la fase " + fase);
        }
    }

    /** @return el ganador, o {@code null} si la partida sigue */
    public Jugador getGanador() {
        return fase == Fase.TERMINADO ? getJugadorActual() : null;
    }

    /** @return el jugador en turno */
    public Jugador getJugadorActual() {
        return jugadores.get(turno);
    }

    /** @return todos los jugadores; el primero es el humano */
    public List<Jugador> getJugadores() {
        return Collections.unmodifiableList(jugadores);
    }

    /** @return la mesa */
    public Mesa getMesa() {
        return mesa;
    }

    /** @return la cantidad de cartas en el mazo */
    public int getCartasEnMazo() {
        return mazo.tamano();
    }

    /** @return la fase actual */
    public Fase getFase() {
        return fase;
    }
}
