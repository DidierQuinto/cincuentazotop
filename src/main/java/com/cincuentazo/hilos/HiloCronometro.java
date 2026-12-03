package com.cincuentazo.hilos;

import java.util.concurrent.Executor;
import java.util.function.Consumer;

/** Hilo que cuenta el tiempo de la partida y lo informa cada segundo. */
public class HiloCronometro extends Thread {

    private final Consumer<String> alCambiar;
    private final Executor interfaz;

    /**
     * @param alCambiar recibe el tiempo con formato mm:ss
     * @param interfaz  ejecutor del hilo gráfico
     */
    public HiloCronometro(Consumer<String> alCambiar, Executor interfaz) {
        super("cronometro");
        this.alCambiar = alCambiar;
        this.interfaz = interfaz;
        setDaemon(true);
    }

    @Override
    public void run() {
        int segundos = 0;
        try {
            while (!isInterrupted()) {
                Thread.sleep(1000);
                segundos++;
                String texto = String.format("%02d:%02d", segundos / 60, segundos % 60);
                interfaz.execute(() -> alCambiar.accept(texto));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
