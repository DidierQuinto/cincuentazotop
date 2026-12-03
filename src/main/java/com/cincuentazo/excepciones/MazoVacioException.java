package com.cincuentazo.excepciones;

/** Excepción propia y marcada: se intentó robar de un mazo sin cartas. */
public class MazoVacioException extends Exception {

    /** @param mensaje detalle del error */
    public MazoVacioException(String mensaje) {
        super(mensaje);
    }
}
