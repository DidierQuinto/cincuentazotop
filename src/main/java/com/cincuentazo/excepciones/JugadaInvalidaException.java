package com.cincuentazo.excepciones;

/** Excepción propia y marcada: la jugada rompe una regla. */
public class JugadaInvalidaException extends Exception {

    /** @param mensaje explicación para el jugador */
    public JugadaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
