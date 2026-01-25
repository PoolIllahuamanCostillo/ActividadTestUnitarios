package es.fplumara.dam1.coche;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;       // anyString(), any(), …

import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@ExtendWith(MockitoExtension.class)
public class CocheServiceTest {

    @Mock
    private  CocheRepository cocheRepository;

    @InjectMocks
    private CocheService cocheService;


    @BeforeEach
    public  void setup(){
        cocheService = new CocheService(cocheRepository);
        //cocheService = new CocheService(null);

    }

    //  ----------- Bloque A: validaMatricula --------
    @ParameterizedTest
    @ValueSource(strings = {"1234ABC", "0000ZZZ", "9876QWE"})
    @DisplayName("Si es válida las matrículas devuelve true")
    public void compruebaMatriculaValidas(String matricula){
        assertTrue(cocheService.validaMatricula(matricula));
    }

    @ParameterizedTest
    @CsvSource({
            "123ABC",      // faltan dígitos
            "12345ABC",    // sobran dígitos
            "1234AB",      // faltan letras
            "1234A1C",     // número en letras
            "1234-ABC",    // guion
            "1234 ABC",    // espacio
            "1234abc"      // minúsculas
    })
    @DisplayName("Si la matrícula es inválidas, devuelve false")
    // @ValueSource(strings = {"111 1ABC","90-90ABC"})
    public void compruebaMatriculaInvalidas(String matricula){
        assertFalse(cocheService.validaMatricula(matricula));
    }

    public void compruebaMatriculaValidasEInvalidas(String matricula, boolean resultadoEsperado){
        assertEquals(resultadoEsperado, cocheService.validaMatricula(matricula));
    }

    @Test
    public void comprobarMatriculaVacia(){
        assertFalse(cocheService.validaMatricula(null));
    }

    // -------- Bloque B: comprarCoche y buscarCoche --------

    @Test
    @DisplayName("comprarCoche: guarda si la matrícula es válida y no lanza excepción")
    public void comprarCocheGuardaSiEsValida() {
        Coche coche = new Coche();
        coche.setMatricula("1234ABC");

        // Act: el metodo no debe lanzar excepción
        assertDoesNotThrow(() -> cocheService.comprarCoche(coche));
        // Assert: se llama exactamente 1 vez a save(coche)
        verify(cocheRepository).save(coche);         // equivalente a times(1)
        verifyNoMoreInteractions(cocheRepository);

    }

    @ParameterizedTest
    @ValueSource(strings = { "12AA", "1234-ABC" })
    @DisplayName("comprarCoche lanza excepción si la matrícula es inválida y NO usa el repo")
    public void comprarCocheSiEsInvalidaLanzaYNoUsaRepo(String matriculaInvalida) {
        Coche coche = new Coche();
        coche.setMatricula(matriculaInvalida);// inválida

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> cocheService.comprarCoche(coche));
        // El repo NO debe ser tocado
        verifyNoInteractions(cocheRepository);
    }

    @Test
    @DisplayName("buscarCoche devuelve lo que devuelve el repositorio y llamas 1 vez")
    public void buscarCocheValidaYDevuelveDelRepo() {
        String matricula = "9999ZZZ";
        Coche fake = new Coche();
        fake.setMatricula(matricula);

        // Stub (preparamos la respuesta del mock)
        when(cocheRepository.findByMatricula(matricula)).thenReturn(fake);
        // Act
        Coche result = cocheService.buscarCoche(matricula);
        // Assert
        assertSame(fake, result);
        verify(cocheRepository, times(1)).findByMatricula(matricula);
        verifyNoMoreInteractions(cocheRepository);
    }


    @ParameterizedTest
    @ValueSource(strings = { "123ABC", "1234-ABC" })
    @DisplayName("buscarCoche: inválida → lanza IllegalArgumentException y NO usa repo")
    public void buscarCocheInvalidaYlanzaExceptionYNoUsaRepo(String matriculaInvalida) {
        assertThrows(IllegalArgumentException.class, () -> cocheService.buscarCoche(matriculaInvalida));
        verifyNoInteractions(cocheRepository);
    }









    // -------------------------

    @Test
    public void comprobarMetodoPruebasVeces(){
        Coche coche = new Coche();
        coche.setMatricula("11111DEFABC");
        assertThrows(IllegalArgumentException.class, ()->cocheService.comprarCoche(coche));
        Mockito.verifyNoInteractions(cocheRepository);
        //cocheService.llamadasAFinByMatricula(5);
        //verify(cocheRepository,times(5)).findByMatricula(anyString());
    }

}
