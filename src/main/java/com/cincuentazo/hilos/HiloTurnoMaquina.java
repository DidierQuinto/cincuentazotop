package com.cincuentazo.hilos;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Hilo que simula el turno de una máquina: espera de 2 a 4 segundos, juega,
 * espera otros 2 a 4 segundos y roba.
 */
public class HiloTurnoMaquina extends Thread {

    private final Runnable jugar;
    private final Runnable robar;
    private final Executor interfaz;

    /**
     * @param jugar    acción de poner la carta
     * @param robar    acción de tomar del mazo
     * @param interfaz ejecutor del hilo gráfico (por ejemplo {@code Platform::runLater})
     */
    public HiloTurnoMaquina(Runnable jugar, Runnable robar, Executor interfaz) {
        super("turno-maquina");
        this.jugar = jugar;
        this.robar = robar;
        this.interfaz = interfaz;
        setDaemon(true);
    }

    @Override
    public void run() {
        try {
            pausar();
            interfaz.execute(jugar);
            pausar();
            interfaz.execute(robar);
        } catch (InterruptedException e) {
            // Se abandonó la partida: el hilo termina.
            Thread.currentThread().interrupt();
        }
    }

    private void pausar() throws InterruptedException {
        Thread.sleep(ThreadLocalRandom.current().nextLong(2000, 4001));
    }
}
