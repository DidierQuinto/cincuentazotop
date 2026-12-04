package com.cincuentazo.modelo;

import java.util.Comparator;
import java.util.Optional;

/** Jugador controlado por la computadora. */
public class JugadorMaquina extends Jugador {

    private static final String[] NOMBRES = {"Jhonathan", "Tadeo", "Laura"};

    /**
     * @param numero número que identifica a la máquina
     */
    public JugadorMaquina(int numero) {
        super(NOMBRES[numero - 1]);
    }

    @Override
    public boolean esMaquina() {
        return true;
    }

    /**
     * Estrategia: elige la jugada que deja la suma más alta, para presionar al siguiente.
     *
     * @param sumaMesa suma actual
     * @return la jugada elegida, o vacío si no puede jugar
     */
    public Optional<Jugada> elegirJugada(int sumaMesa) {
        return getMano().stream()
                .flatMap(carta -> carta.puntosValidos(sumaMesa).stream()
                        .map(puntos -> new Jugada(carta, puntos)))
                .max(Comparator.comparingInt(Jugada::puntos));
    }
}
