package es.fplumara.dam1.operaciones;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Nested;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;
import org.junit.jupiter.params.provider.Arguments;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OperacionesTest {

//    ======== ACTIVIDAD 1: calificacion(double) =========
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
    public void calificacionNotasValidas(double nota, String resultadoEsperado) {
        String resultado = Operaciones.calificacion(nota);
        assertEquals(resultadoEsperado,resultado);
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException para notas fuera de rango")
    public void calificacionNotasInvalidas(){
        // CASO -0.01
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class, () -> Operaciones.calificacion(10.01));
        assertEquals("Nota fuera de rango", ex1.getMessage());


        // Caso 10.01
        IllegalArgumentException ex2 =
                assertThrows(IllegalArgumentException.class, () -> Operaciones.calificacion(10.01));
        assertEquals("Nota fuera de rango", ex2.getMessage());

    }


    // ========= ACTIVIDAD 2: media(double notas) =========

    public static Stream<Arguments> casosMedia() {
        return Stream.of(
                Arguments.of(new double[]{5.0, 7.0}, 6.0),
                Arguments.of(new double[]{10.0}, 10.0),
                Arguments.of(new double[]{0.0, 0.0, 0.0}, 0.0),
                Arguments.of(new double[]{4.0, 6.0, 8.0}, (4.0 + 6.0 + 8.0) / 3.0),
                Arguments.of(new double[]{9.5, 8.5}, 9.0)
        );
    }

    @DisplayName("Casos con @MethodSource")
    @ParameterizedTest
    @MethodSource("casosMedia")
    public void mediaCalcularEsperado(double[] notas, double esperado) {
        double resultado = Operaciones.media(notas);
        assertEquals(esperado, resultado, 0.0001);
    }

    @DisplayName("assertAll con tres medias distintas")
    @Test
    void mediaVariosCasos() {
        assertAll(
                () -> assertEquals(6.0, Operaciones.media(5.0, 7.0), 0.0001),
                () -> assertEquals(10.0, Operaciones.media(10.0), 0.0001),
                () -> assertEquals(0.0, Operaciones.media(0.0, 0.0, 0.0), 0.0001)
        );
    }

    @Nested
    @DisplayName("Casos Invalidos: excepciones de media")
    public class CasosInvalidos {
        @DisplayName("sin notas → IllegalArgumentException")
        @Test
        public void mediaSinNotasLanzaExcepcion() {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> Operaciones.media());
            assertEquals("No hay notas", ex.getMessage());
        }

        @DisplayName("media: null → IllegalArgumentException")
        @Test
        public void mediaNullLanzaExcepcion() {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> Operaciones.media((double[]) null));
            assertEquals("No hay notas", ex.getMessage());
        }
    }
}



