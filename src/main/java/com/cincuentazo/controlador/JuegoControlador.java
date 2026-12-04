package com.cincuentazo.controlador;

import com.cincuentazo.App;
import com.cincuentazo.excepciones.JugadaInvalidaException;
import com.cincuentazo.hilos.HiloCronometro;
import com.cincuentazo.hilos.HiloTurnoMaquina;
import com.cincuentazo.modelo.Carta;
import com.cincuentazo.modelo.Fase;
import com.cincuentazo.modelo.Juego;
import com.cincuentazo.modelo.Jugada;
import com.cincuentazo.modelo.Jugador;
import com.cincuentazo.modelo.JugadorMaquina;
import com.cincuentazo.vista.CartaVista;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

import java.util.List;
import java.util.Optional;

/** Controlador de la partida: conecta el modelo {@link Juego} con la vista. */
public class JuegoControlador {

    @FXML private HBox zonaMaquinas;
    @FXML private HBox zonaMano;
    @FXML private Button botonMazo;
    @FXML private HBox zonaCartaMesa;
    @FXML private Label etiquetaSuma;
    @FXML private Label etiquetaEstado;
    @FXML private Label etiquetaTiempo;
    @FXML private ListView<String> historial;
    @FXML private Pane capaCelebracion;

    private App app;
    private Juego juego;
    private HiloCronometro cronometro;
    private HiloTurnoMaquina hiloMaquina;
    private boolean cerrado;
    private boolean celebracionMostrada;

    /**
     * Arranca la partida.
     *
     * @param app   aplicación
     * @param juego modelo ya repartido
     */
    public void iniciar(App app, Juego juego) {
        this.app = app;
        this.juego = juego;
        cronometro = new HiloCronometro(etiquetaTiempo::setText, Platform::runLater);
        cronometro.start();
        registrar("La mesa inicia con " + juego.getMesa().getUltimaCarta());
        actualizarVista();
        continuarTurno();
    }

    /** Si el turno es de una máquina, lanza su hilo. */
    private void continuarTurno() {
        if (juego.getFase() == Fase.TERMINADO) {
            terminar();
        } else if (juego.getJugadorActual().esMaquina()) {
            hiloMaquina = new HiloTurnoMaquina(this::jugarMaquina, this::robarYSeguir, Platform::runLater);
            hiloMaquina.start();
        }
    }

    private void jugarMaquina() {
        if (cerrado) {
            return;
        }
        JugadorMaquina maquina = (JugadorMaquina) juego.getJugadorActual();
        // El modelo garantiza que quien está en turno tiene al menos una jugada.
        ejecutar(maquina.elegirJugada(juego.getMesa().getSuma()).orElseThrow());
    }

    private void alElegirCarta(Carta carta) {
        List<Integer> opciones = carta.puntosValidos(juego.getMesa().getSuma());
        if (opciones.size() > 1) {
            // El As permite elegir entre 1 y 10.
            ChoiceDialog<Integer> dialogo = new ChoiceDialog<>(opciones.get(1), opciones);
            dialogo.setTitle("As");
            dialogo.setHeaderText("¿Cuánto quieres sumar con el As?");
            Optional<Integer> eleccion = dialogo.showAndWait();
            eleccion.ifPresent(puntos -> ejecutar(new Jugada(carta, puntos)));
        } else {
            // Si no hay opciones, el modelo rechaza la jugada con su excepción.
            int puntos = opciones.isEmpty() ? carta.valor().getPuntos().get(0) : opciones.get(0);
            ejecutar(new Jugada(carta, puntos));
        }
    }

    private void ejecutar(Jugada jugada) {
        String nombre = juego.getJugadorActual().getNombre();
        try {
            juego.jugar(jugada);
            registrar(nombre + ": " + jugada.carta() + " (" + String.format("%+d", jugada.puntos()) + ")");
            actualizarVista();
        } catch (JugadaInvalidaException e) {
            etiquetaEstado.setText(e.getMessage());
        }
    }

    @FXML
    private void alRobar() {
        robarYSeguir();
    }

    private void robarYSeguir() {
        if (cerrado) {
            return;
        }
        for (Jugador eliminado : juego.robar()) {
            registrar(eliminado.getNombre() + " quedó fuera del juego");
        }
        actualizarVista();
        continuarTurno();
    }

    /** Redibuja toda la pantalla a partir del estado del modelo. */
    private void actualizarVista() {
        boolean turnoHumano = juego.getFase() != Fase.TERMINADO && !juego.getJugadorActual().esMaquina();

        dibujarMaquinas();
        dibujarMano(turnoHumano && juego.getFase() == Fase.JUGAR);

        zonaCartaMesa.getChildren().setAll(CartaVista.bocaArriba(juego.getMesa().getUltimaCarta()));
        etiquetaSuma.setText(String.valueOf(juego.getMesa().getSuma()));
        botonMazo.setText("Mazo\n" + juego.getCartasEnMazo());
        botonMazo.setDisable(!(turnoHumano && juego.getFase() == Fase.ROBAR));

        if (turnoHumano) {
            etiquetaEstado.setText(juego.getFase() == Fase.JUGAR
                    ? "Tu turno: elige una carta"
                    : "Toma una carta del mazo");
        } else if (juego.getFase() != Fase.TERMINADO) {
            etiquetaEstado.setText("Turno de " + juego.getJugadorActual().getNombre() + "...");
        }
    }

    private void dibujarMaquinas() {
        zonaMaquinas.getChildren().clear();
        for (Jugador jugador : juego.getJugadores()) {
            if (!jugador.esMaquina()) {
                continue;
            }
            HBox cartas = new HBox(4);
            cartas.setAlignment(Pos.CENTER);
            jugador.getMano().forEach(carta -> cartas.getChildren().add(CartaVista.bocaAbajo()));
            String titulo = jugador.getNombre() + (jugador.estaEliminado() ? " (eliminada)" : "");
            VBox panel = new VBox(6, new Label(titulo), cartas);
            panel.getStyleClass().add("panel-jugador");
            if (juego.getJugadorActual() == jugador) {
                panel.getStyleClass().add("en-turno");
            }
            zonaMaquinas.getChildren().add(panel);
        }
    }

    private void dibujarMano(boolean puedeElegir) {
        zonaMano.getChildren().clear();
        Jugador humano = juego.getJugadores().get(0);
        if (humano.estaEliminado()) {
            zonaMano.getChildren().add(new Label("Has sido eliminado"));
            return;
        }
        for (Carta carta : humano.getMano()) {
            Button boton = CartaVista.bocaArriba(carta);
            boton.setDisable(!puedeElegir);
            if (puedeElegir) {
                if (carta.esJugable(juego.getMesa().getSuma())) {
                    boton.getStyleClass().add("jugable");
                }
                boton.setOnAction(evento -> alElegirCarta(carta));
            }
            zonaMano.getChildren().add(boton);
        }
    }

    private void terminar() {
        if (celebracionMostrada) return;
        celebracionMostrada = true;
        cronometro.interrupt();
        String nombre = juego.getGanador().getNombre();
        String mensaje = "¡" + nombre + " gana la partida!";
        etiquetaEstado.setText(mensaje);
        registrar(mensaje);
        mostrarCelebracion(nombre);
    }

    private void mostrarCelebracion(String nombre) {
        capaCelebracion.getChildren().clear();
        capaCelebracion.setVisible(true);
        capaCelebracion.setMouseTransparent(false);

        VBox tarjeta = new VBox(10);
        tarjeta.setAlignment(Pos.CENTER);
        tarjeta.setMaxWidth(420);
        tarjeta.setMaxHeight(190);
        tarjeta.getStyleClass().add("celebracion-tarjeta");
        Label corona = new Label("🏆  ¡TENEMOS GANADOR!  🏆");
        corona.getStyleClass().add("celebracion-kicker");
        Label ganador = new Label(nombre);
        ganador.getStyleClass().add("celebracion-nombre");
        Label subtitulo = new Label("¡Victoria espectacular!");
        subtitulo.getStyleClass().add("celebracion-subtitulo");
        tarjeta.getChildren().addAll(corona, ganador, subtitulo);
        capaCelebracion.getChildren().add(tarjeta);
        tarjeta.layoutXProperty().bind(capaCelebracion.widthProperty().subtract(tarjeta.widthProperty()).divide(2));
        tarjeta.layoutYProperty().bind(capaCelebracion.heightProperty().subtract(tarjeta.heightProperty()).divide(2));

        ScaleTransition entrada = new ScaleTransition(Duration.millis(650), tarjeta);
        entrada.setFromX(0.35);
        entrada.setFromY(0.35);
        entrada.setToX(1);
        entrada.setToY(1);
        entrada.setInterpolator(javafx.animation.Interpolator.EASE_OUT);
        FadeTransition aparecer = new FadeTransition(Duration.millis(450), tarjeta);
        aparecer.setFromValue(0);
        aparecer.setToValue(1);
        new ParallelTransition(entrada, aparecer).play();

        Color[] colores = {Color.GOLD, Color.HOTPINK, Color.DEEPSKYBLUE, Color.LIMEGREEN,
                Color.ORANGE, Color.MEDIUMPURPLE, Color.WHITE};
        for (int i = 0; i < 90; i++) {
            Circle particula = new Circle(3 + Math.random() * 5, colores[i % colores.length]);
            particula.setCenterX(Math.random() * 700);
            particula.setCenterY(-12 - Math.random() * 100);
            capaCelebracion.getChildren().add(particula);
            TranslateTransition caer = new TranslateTransition(Duration.millis(1600 + Math.random() * 1500), particula);
            caer.setByY(500 + Math.random() * 250);
            caer.setByX(-100 + Math.random() * 200);
            caer.setDelay(Duration.millis(Math.random() * 500));
            FadeTransition desvanecer = new FadeTransition(Duration.millis(700), particula);
            desvanecer.setFromValue(1);
            desvanecer.setToValue(0);
            desvanecer.setDelay(Duration.millis(1500));
            new ParallelTransition(caer, desvanecer).play();
        }
    }

    private void registrar(String texto) {
        historial.getItems().add(0, texto);
    }

    @FXML
    private void alVolver() {
        cerrado = true;
        cronometro.interrupt();
        if (hiloMaquina != null) {
            hiloMaquina.interrupt();
        }
        app.mostrarMenu();
    }
}
