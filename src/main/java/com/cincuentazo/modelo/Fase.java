package com.cincuentazo.modelo;

/** Momento en el que se encuentra la partida. */
public enum Fase {
    /** El jugador en turno debe poner una carta. */
    JUGAR,
    /** El jugador en turno debe robar del mazo. */
    ROBAR,
    /** Solo queda un jugador. */
    TERMINADO
}
