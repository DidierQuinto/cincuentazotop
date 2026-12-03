package com.cincuentazo.modelo;

import com.cincuentazo.excepciones.MazoVacioException;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Pruebas del mazo. */
class MazoTest {

    @Test
    void barajaNuevaTiene52CartasDistintas() throws MazoVacioException {
        Mazo mazo = Mazo.nuevoBarajado();
        Set<Carta> vistas = new HashSet<>();
        while (mazo.tamano() > 0) {
            vistas.add(mazo.tomar());
        }
        assertEquals(52, vistas.size());
    }

    @Test
    void tomarDeUnMazoVacioLanzaExcepcion() {
        Mazo mazo = new Mazo(List.of());
        assertThrows(MazoVacioException.class, mazo::tomar);
    }

    @Test
    void lasCartasDevueltasQuedanAlFinal() throws MazoVacioException {
        Carta primera = new Carta(Valor.DOS, Palo.PICAS);
        Carta devuelta = new Carta(Valor.TRES, Palo.PICAS);
        Mazo mazo = new Mazo(List.of(primera));
        mazo.agregarAlFinal(List.of(devuelta));
        assertEquals(primera, mazo.tomar());
        assertEquals(devuelta, mazo.tomar());
    }
}
