package com.cincuentazo.modelo;

import com.cincuentazo.excepciones.JugadaInvalidaException;

import java.util.ArrayList;
import java.util.List;

/**
 * Pila de cartas boca arriba y suma acumulada.
 */
public class Mesa {

    /** Máximo que puede alcanzar la suma. */
    public static final int LIMITE = 50;

    private final List<Carta> pila = new ArrayList<>();
    private int suma;

    /**
     * Pone la primera carta. El As inicial vale 1.
     *
     * @param carta carta inicial
     */
    public void colocarInicial(Carta carta) {
        pila.add(carta);
        suma = carta.valor().getPuntos().get(0);
    }

    /**
     * Pone una carta encima de la anterior y actualiza la suma.
     *
     * @param jugada carta y puntos elegidos
     * @throws JugadaInvalidaException si los puntos no corresponden a la carta o se pasa de 50
     */
    public void colocar(Jugada jugada) throws JugadaInvalidaException {
        if (!jugada.carta().puntosValidos(suma).contains(jugada.puntos())) {
            throw new JugadaInvalidaException("No puedes jugar " + jugada.carta()
                    + ": la suma no puede pasar de " + LIMITE);
        }
        pila.add(jugada.carta());
        suma += jugada.puntos();
    }

    /**
     * Retira todas las cartas menos la última jugada. La suma no cambia.
     *
     * @return las cartas retiradas
     */
    public List<Carta> retirarTodasMenosUltima() {
        List<Carta> anteriores = pila.subList(0, Math.max(0, pila.size() - 1));
        List<Carta> retiradas = new ArrayList<>(anteriores);
        anteriores.clear();
        return retiradas;
    }

    /** @return la carta visible */
    public Carta getUltimaCarta() {
        return pila.get(pila.size() - 1);
    }

    /** @return la suma actual */
    public int getSuma() {
        return suma;
    }
}
