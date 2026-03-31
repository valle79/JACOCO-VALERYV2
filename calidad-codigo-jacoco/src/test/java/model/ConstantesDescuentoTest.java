package model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import vallegrande.edu.pe.model.ConstantesDescuento;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase de constantes ConstantesDescuento.
 */
@DisplayName("ConstantesDescuento - Pruebas Unitarias")
class ConstantesDescuentoTest {

    @Test
    @DisplayName("UMBRAL_DESCUENTO_ADICIONAL debe ser 500.0")
    void testUmbralDescuentoAdicional() {
        assertEquals(500.0, ConstantesDescuento.UMBRAL_DESCUENTO_ADICIONAL, 0.001);
    }

    @Test
    @DisplayName("MONTO_DESCUENTO_ADICIONAL debe ser 20.0")
    void testMontoDescuentoAdicional() {
        assertEquals(20.0, ConstantesDescuento.MONTO_DESCUENTO_ADICIONAL, 0.001);
    }

    @Test
    @DisplayName("Constructor privado debe lanzar UnsupportedOperationException")
    void testConstructorPrivado() throws NoSuchMethodException {
        Constructor<ConstantesDescuento> constructor = ConstantesDescuento.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        
        assertThrows(InvocationTargetException.class, constructor::newInstance);
        
        try {
            constructor.newInstance();
        } catch (InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException);
            assertEquals("Clase de constantes no instanciable", e.getCause().getMessage());
        } catch (InstantiationException | IllegalAccessException e) {
            fail("No se esperaba esta excepción: " + e.getMessage());
        }
    }
}
