package com.cincuentazo.modelo;

import java.util.List;

/**
 * Carta de póker. Es inmutable.
 *
 * @param valor valor de la carta
 * @param palo  palo de la carta
 */
public record Carta(Valor valor, Palo palo) {

    /**
     * @param sumaMesa suma actual de la mesa
     * @return los puntos con los que la carta se puede jugar sin pasar de 50
     */
    public List<Integer> puntosValidos(int sumaMesa) {
        return valor.getPuntos().stream()
                .filter(puntos -> sumaMesa + puntos <= Mesa.LIMITE)
                .toList();
    }

    /**
     * @param sumaMesa suma actual de la mesa
     * @return {@code true} si la carta se puede jugar
     */
    public boolean esJugable(int sumaMesa) {
        return !puntosValidos(sumaMesa).isEmpty();
    }

    @Override
    public String toString() {
        return valor.getTexto() + palo.getSimbolo();
    }
}
