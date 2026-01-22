package es.fplumara.dam1.operaciones;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OperacionesTest {

    @ParameterizedTest
    @CsvSource({
            "0.0,INSUFICIENTE",
            "4.99,INSUFICIENTE",
            "5.0,APROBADO",
            "6.99,APROBADO",
            "7.0,NOTABLE",
            "8.99,NOTABLE",
            "9.0,SOBRESALIENTE",
            "10.0,SOBRESALIENTE",
    })
    @DisplayName("Comprueba las notas válidas")
    public void clasificacionNotasValidas(double nota, String resultadoEsperado) {
        String resultado = Operaciones.calificacion(nota);
        assertEquals(resultadoEsperado,resultado);
    }

    @ParameterizedTest
    @ValueSource (doubles = {-0.01, 10.01})
    @DisplayName("Lanza IllegalArgumentException para notas fuera de rango")
    // Argumento del metodo del test:
    public void clasificacionNotasInvalidas(double notaInvalida){
        assertThrows(IllegalArgumentException.class, () -> Operaciones.calificacion(notaInvalida));
    }

    // Comprobar el mensaje de la excepción, no los valores inválidos.
    @Test
    @DisplayName("Mensaje si la nota está fuera de rango")
    void mensajeExcepcionFueraDeRango() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> Operaciones.calificacion(10.01),
                () -> Operaciones.calificacion(-0.01)
        );
        assertEquals("La nota debe estar entre 0 y 10", ex.getMessage());
    }




}

