package com.cincuentazo.modelo;

/** Los cuatro palos de una baraja de póker. */
public enum Palo {
    CORAZONES("♥", true),
    DIAMANTES("♦", true),
    TREBOLES("♣", false),
    PICAS("♠", false);

    private final String simbolo;
    private final boolean rojo;

    Palo(String simbolo, boolean rojo) {
        this.simbolo = simbolo;
        this.rojo = rojo;
    }

    /** @return el símbolo que se dibuja en la carta */
    public String getSimbolo() {
        return simbolo;
    }

    /** @return {@code true} si el palo se pinta en rojo */
    public boolean esRojo() {
        return rojo;
    }
}
