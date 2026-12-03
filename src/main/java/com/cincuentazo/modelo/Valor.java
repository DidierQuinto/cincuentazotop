package com.cincuentazo.modelo;

import java.util.List;

/**
 * Valores de las cartas y lo que cada uno puede sumar a la mesa.
 */
public enum Valor {
    AS("A", 1, 10),
    DOS("2", 2),
    TRES("3", 3),
    CUATRO("4", 4),
    CINCO("5", 5),
    SEIS("6", 6),
    SIETE("7", 7),
    OCHO("8", 8),
    NUEVE("9", 0),
    DIEZ("10", 10),
    J("J", -10),
    Q("Q", -10),
    K("K", -10);

    private final String texto;
    private final List<Integer> puntos;

    Valor(String texto, Integer... puntos) {
        this.texto = texto;
        this.puntos = List.of(puntos);
    }

    /** @return el texto que se muestra en la carta */
    public String getTexto() {
        return texto;
    }

    /** @return los puntos posibles, de menor a mayor (solo el As tiene dos) */
    public List<Integer> getPuntos() {
        return puntos;
    }
}
