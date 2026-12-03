package com.cincuentazo.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Participante del juego, humano o máquina.
 */
public abstract class Jugador {

    private final String nombre;
    private final List<Carta> mano = new ArrayList<>();
    private boolean eliminado;

    /**
     * @param nombre nombre que se muestra en pantalla
     */
    protected Jugador(String nombre) {
        this.nombre = nombre;
    }

    /** @return {@code true} si lo controla la computadora */
    public abstract boolean esMaquina();

    /** @param carta carta que entra a la mano */
    public void recibir(Carta carta) {
        mano.add(carta);
    }

    /** @param carta carta que sale de la mano */
    public void descartar(Carta carta) {
        mano.remove(carta);
    }

    /**
     * @param sumaMesa suma actual
     * @return {@code true} si al menos una carta se puede jugar
     */
    public boolean puedeJugar(int sumaMesa) {
        return mano.stream().anyMatch(carta -> carta.esJugable(sumaMesa));
    }

    /**
     * Marca al jugador como eliminado y vacía su mano.
     *
     * @return las cartas que tenía
     */
    public List<Carta> eliminar() {
        List<Carta> devueltas = new ArrayList<>(mano);
        mano.clear();
        eliminado = true;
        return devueltas;
    }

    /** @return la mano, de solo lectura */
    public List<Carta> getMano() {
        return Collections.unmodifiableList(mano);
    }

    /** @return el nombre */
    public String getNombre() {
        return nombre;
    }

    /** @return {@code true} si ya salió del juego */
    public boolean estaEliminado() {
        return eliminado;
    }
}
