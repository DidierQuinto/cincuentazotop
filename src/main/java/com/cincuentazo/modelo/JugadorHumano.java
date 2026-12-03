package com.cincuentazo.modelo;

/** Jugador que decide desde la interfaz. */
public class JugadorHumano extends Jugador {

    /** Crea al jugador humano. */
    public JugadorHumano() {
        super("Tú");
    }

    @Override
    public boolean esMaquina() {
        return false;
    }
}
