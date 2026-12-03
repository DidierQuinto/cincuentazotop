package com.cincuentazo.modelo;

/**
 * Una carta junto con los puntos con los que se va a jugar.
 *
 * @param carta  carta elegida
 * @param puntos puntos que sumará a la mesa
 */
public record Jugada(Carta carta, int puntos) {
}
