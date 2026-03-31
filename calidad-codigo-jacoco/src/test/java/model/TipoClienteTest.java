package model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import vallegrande.edu.pe.model.TipoCliente;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para el enum TipoCliente.
 */
@DisplayName("TipoCliente - Pruebas Unitarias")
class TipoClienteTest {

    @Test
    @DisplayName("VIP debe tener 20% de descuento")
    void testVIPDescuento() {
        assertEquals(0.20, TipoCliente.VIP.getPorcentajeDescuento(), 0.001);
    }

    @Test
    @DisplayName("REGULAR debe tener 10% de descuento")
    void testRegularDescuento() {
        assertEquals(0.10, TipoCliente.REGULAR.getPorcentajeDescuento(), 0.001);
    }

    @Test
    @DisplayName("NUEVO debe tener 0% de descuento")
    void testNuevoDescuento() {
        assertEquals(0.0, TipoCliente.NUEVO.getPorcentajeDescuento(), 0.001);
    }

    @Test
    @DisplayName("fromString con 'VIP' debe retornar TipoCliente.VIP")
    void testFromStringVIP() {
        assertEquals(TipoCliente.VIP, TipoCliente.fromString("VIP"));
    }

    @Test
    @DisplayName("fromString con 'vip' en minúsculas debe retornar TipoCliente.VIP")
    void testFromStringVIPMinusculas() {
        assertEquals(TipoCliente.VIP, TipoCliente.fromString("vip"));
    }

    @Test
    @DisplayName("fromString con 'REGULAR' debe retornar TipoCliente.REGULAR")
    void testFromStringRegular() {
        assertEquals(TipoCliente.REGULAR, TipoCliente.fromString("REGULAR"));
    }

    @Test
    @DisplayName("fromString con 'NUEVO' debe retornar TipoCliente.NUEVO")
    void testFromStringNuevo() {
        assertEquals(TipoCliente.NUEVO, TipoCliente.fromString("NUEVO"));
    }

    @Test
    @DisplayName("fromString con valor desconocido debe retornar TipoCliente.NUEVO")
    void testFromStringDesconocido() {
        assertEquals(TipoCliente.NUEVO, TipoCliente.fromString("DESCONOCIDO"));
    }

    @Test
    @DisplayName("fromString con null debe retornar TipoCliente.NUEVO")
    void testFromStringNull() {
        assertEquals(TipoCliente.NUEVO, TipoCliente.fromString(null));
    }

    @Test
    @DisplayName("fromString con string vacío debe retornar TipoCliente.NUEVO")
    void testFromStringVacio() {
        assertEquals(TipoCliente.NUEVO, TipoCliente.fromString(""));
    }

    @Test
    @DisplayName("fromString con espacios debe retornar TipoCliente.NUEVO")
    void testFromStringEspacios() {
        assertEquals(TipoCliente.NUEVO, TipoCliente.fromString("   "));
    }
}
