package com.cincuentazo;

import com.cincuentazo.controlador.JuegoControlador;
import com.cincuentazo.controlador.MenuControlador;
import com.cincuentazo.modelo.Juego;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;

/** Aplicación JavaFX: administra la ventana y el cambio entre pantallas. */
public class App extends Application {

    private Stage ventana;

    @Override
    public void start(Stage stage) {
        ventana = stage;
        ventana.setTitle("Cincuentazo");
        ventana.setScene(new Scene(new javafx.scene.layout.StackPane(), 1000, 720));
        ventana.setMinWidth(1000);
        ventana.setMinHeight(720);
        ventana.getScene().getStylesheets().add(
                Objects.requireNonNull(App.class.getResource("vista/estilos.css")).toExternalForm());
        mostrarMenu();
        ventana.show();
    }

    /** Muestra la pantalla de inicio. */
    public void mostrarMenu() {
        MenuControlador controlador = cargar("vista/menu.fxml");
        controlador.setApp(this);
    }

    /** @param maquinas cantidad de máquinas de la nueva partida */
    public void mostrarJuego(int maquinas) {
        JuegoControlador controlador = cargar("vista/juego.fxml");
        controlador.iniciar(this, new Juego(maquinas));
    }

    /** Carga un FXML, lo pone en la ventana y devuelve su controlador. */
    private <T> T cargar(String fxml) {
        try {
            FXMLLoader cargador = new FXMLLoader(App.class.getResource(fxml));
            Parent raiz = cargador.load();
            ventana.getScene().setRoot(raiz);
            return cargador.getController();
        } catch (IOException e) {
            // IOException es marcada; sin la vista la aplicación no puede continuar.
            throw new UncheckedIOException("No se pudo cargar " + fxml, e);
        }
    }
}
