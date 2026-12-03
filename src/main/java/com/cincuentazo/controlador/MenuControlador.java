package com.cincuentazo.controlador;

import com.cincuentazo.App;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;

/** Controlador de la pantalla de inicio. */
public class MenuControlador {

    @FXML private ToggleGroup grupoMaquinas;
    @FXML private Button botonJugar;

    private App app;

    /** @param app aplicación que permite cambiar de pantalla */
    public void setApp(App app) {
        this.app = app;
    }

    @FXML
    private void initialize() {
        // Solo se puede iniciar cuando ya se eligió la cantidad.
        botonJugar.disableProperty().bind(grupoMaquinas.selectedToggleProperty().isNull());
    }

    @FXML
    private void alJugar() {
        ToggleButton elegido = (ToggleButton) grupoMaquinas.getSelectedToggle();
        app.mostrarJuego(Integer.parseInt(elegido.getText()));
    }
}
