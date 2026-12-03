package com.cincuentazo.excepciones;

/** Excepción propia y no marcada: cantidad de máquinas fuera del rango 1 a 3. */
public class CantidadJugadoresInvalidaException extends IllegalArgumentException {

    /** @param cantidad valor recibido */
    public CantidadJugadoresInvalidaException(int cantidad) {
        super("La cantidad de máquinas debe estar entre 1 y 3, no " + cantidad);
    }
}
