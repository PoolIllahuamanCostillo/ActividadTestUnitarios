package es.fplumara.dam1.facturacion;

import es.fplumara.dam1.facturacion.FacturaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import  org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class FacturaServiceTest {

    private FacturaService facturaService;

    @Mock
    private Calculadora calculadora;

   @BeforeEach
    public void setUp(){
        facturaService = new FacturaService(calculadora);

    }

    @Test
    public void testTotalConIVA(){

        // 1) Preparación (stub): definimos exactamente qué debe devolver el mock
        // Si se llama a sumar(100, 21), el mock devolverá 121
        when(calculadora.sumar(100, 21)).thenReturn(121);

        // 2) Ejecución: llamamos al metodo que se está probando
        int resultado = facturaService.totalConIva(100);

        // 3) Aserción: comprobamos el valor devuelto
        assertEquals(121, resultado, "totalConIva(100) debe devolver 121");

        // 4) Verificaciones del mock:
        //    - que se llamó exactamente 1 vez a sumar(100, 21)
        verify(calculadora, times(1)).sumar(100, 21);

        //    - que no hubo ninguna otra interacción con el mock
        verifyNoMoreInteractions(calculadora);
    }

    // BONUS
    @Test
    public void totalConIvaBonus() {
        // Stub para el caso base 0
        when(calculadora.sumar(0, 21)).thenReturn(21);

        int resultadoBonus = facturaService.totalConIva(0);

        assertEquals(21, resultadoBonus, "totalConIvaBonus(0) debe devolver 21");

        verify(calculadora, times(1)).sumar(0, 21);
        verifyNoMoreInteractions(calculadora);
    }
}




