package com.cincuentazo.modelo;

import com.cincuentazo.excepciones.MazoVacioException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * Mazo boca abajo. Se roba por el principio y se devuelve por el final.
 */
public class Mazo {

    private final LinkedList<Carta> cartas;

    /**
     * Crea un mazo con las cartas en el orden recibido.
     *
     * @param cartasIniciales cartas del mazo; la primera es la de arriba
     */
    public Mazo(List<Carta> cartasIniciales) {
        this.cartas = new LinkedList<>(cartasIniciales);
    }

    /** @return una baraja completa de 52 cartas ya mezclada */
    public static Mazo nuevoBarajado() {
        List<Carta> baraja = new ArrayList<>();
        for (Palo palo : Palo.values()) {
            for (Valor valor : Valor.values()) {
                baraja.add(new Carta(valor, palo));
            }
        }
        Collections.shuffle(baraja);
        return new Mazo(baraja);
    }

    /**
     * Saca la carta de arriba.
     *
     * @return la carta robada
     * @throws MazoVacioException si no quedan cartas
     */
    public Carta tomar() throws MazoVacioException {
        if (cartas.isEmpty()) {
            throw new MazoVacioException("No quedan cartas en el mazo");
        }
        return cartas.removeFirst();
    }

    /**
     * @param nuevas cartas que se ponen al final del mazo
     */
    public void agregarAlFinal(List<Carta> nuevas) {
        cartas.addAll(nuevas);
    }

    /** @return cantidad de cartas disponibles */
    public int tamano() {
        return cartas.size();
    }
}
