package vallegrande.edu.pe;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Main.
 * Verifica que el método main ejecute correctamente y muestre la salida esperada.
 */
@DisplayName("Main - Pruebas Unitarias")
class MainTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("Main debe ejecutarse sin errores")
    void testMainEjecucionExitosa() {
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    @DisplayName("Main debe mostrar el título del sistema")
    void testMainMuestraTitulo() {
        Main.main(new String[]{});
        String output = outputStream.toString();
        assertTrue(output.contains("Sistema de Gestión de Pedidos"));
    }

    @Test
    @DisplayName("Main debe mostrar ejemplo de Cliente VIP")
    void testMainMuestraClienteVIP() {
        Main.main(new String[]{});
        String output = outputStream.toString();
        assertTrue(output.contains("Cliente VIP"));
        assertTrue(output.contains("240.0")); // 100 * 3 * 0.8 = 240
    }

    @Test
    @DisplayName("Main debe mostrar ejemplo de Cliente Regular")
    void testMainMuestraClienteRegular() {
        Main.main(new String[]{});
        String output = outputStream.toString();
        assertTrue(output.contains("Cliente Regular"));
        assertTrue(output.contains("180.0")); // 100 * 2 * 0.9 = 180
    }

    @Test
    @DisplayName("Main debe mostrar ejemplo de Cliente Nuevo")
    void testMainMuestraClienteNuevo() {
        Main.main(new String[]{});
        String output = outputStream.toString();
        assertTrue(output.contains("Cliente Nuevo"));
        assertTrue(output.contains("250.0")); // 50 * 5 = 250
    }

    @Test
    @DisplayName("Main debe mostrar ejemplo con descuento adicional")
    void testMainMuestraDescuentoAdicional() {
        Main.main(new String[]{});
        String output = outputStream.toString();
        assertTrue(output.contains("descuento adicional"));
        assertTrue(output.contains("540.0")); // 100 * 7 * 0.8 - 20 = 540
    }

    @Test
    @DisplayName("Main debe mostrar todos los ejemplos en orden")
    void testMainMuestraTodosLosEjemplos() {
        Main.main(new String[]{});
        String output = outputStream.toString();
        
        int posVIP = output.indexOf("Cliente VIP");
        int posRegular = output.indexOf("Cliente Regular");
        int posNuevo = output.indexOf("Cliente Nuevo");
        int posDescuentoAdicional = output.indexOf("descuento adicional");
        
        assertTrue(posVIP > 0);
        assertTrue(posRegular > posVIP);
        assertTrue(posNuevo > posRegular);
        assertTrue(posDescuentoAdicional > posNuevo);
    }
}
