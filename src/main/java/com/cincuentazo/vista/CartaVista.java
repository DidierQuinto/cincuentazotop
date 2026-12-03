package com.cincuentazo.vista;

import com.cincuentazo.modelo.Carta;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;

/** Fábrica de los componentes gráficos que representan cartas. */
public final class CartaVista {

    private CartaVista() {
    }

    /**
     * @param carta carta a mostrar
     * @return botón que muestra valor y palo
     */
    public static Button bocaArriba(Carta carta) {
        Button boton = new Button(carta.valor().getTexto() + "\n" + carta.palo().getSimbolo());
        boton.getStyleClass().addAll("carta", carta.palo().esRojo() ? "roja" : "negra");
        return boton;
    }

    /** @return reverso de una carta */
    public static Region bocaAbajo() {
        Region reverso = new Region();
        reverso.getStyleClass().add("reverso");
        return reverso;
    }
}
