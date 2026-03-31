package service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import vallegrande.edu.pe.service.PedidoService;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de pruebas exhaustiva para PedidoService.
 * Cubre todos los escenarios posibles incluyendo casos límite.
 */
@DisplayName("PedidoService - Pruebas Unitarias")
public class PedidoServiceTest {

    private PedidoService service;

    @BeforeEach
    void setUp() {
        service = new PedidoService();
    }

    @Nested
    @DisplayName("Pruebas de descuentos por tipo de cliente")
    class DescuentosPorTipoCliente {

        @Test
        @DisplayName("Cliente VIP debe recibir 20% de descuento")
        void testClienteVIP() {
            double total = service.calcularTotal(100, 2, "VIP");
            assertEquals(160, total, 0.01);
        }

        @Test
        @DisplayName("Cliente REGULAR debe recibir 10% de descuento")
        void testClienteRegular() {
            double total = service.calcularTotal(100, 2, "REGULAR");
            assertEquals(180, total, 0.01);
        }

        @Test
        @DisplayName("Cliente NUEVO no debe recibir descuento")
        void testClienteNuevo() {
            double total = service.calcularTotal(100, 2, "NUEVO");
            assertEquals(200, total, 0.01);
        }

        @Test
        @DisplayName("Tipo de cliente desconocido debe tratarse como NUEVO")
        void testTipoClienteDesconocido() {
            double total = service.calcularTotal(100, 2, "OTRO");
            assertEquals(200, total, 0.01);
        }

        @Test
        @DisplayName("Tipo de cliente en minúsculas debe funcionar")
        void testTipoClienteMinusculas() {
            double total = service.calcularTotal(100, 2, "vip");
            assertEquals(160, total, 0.01);
        }

        @Test
        @DisplayName("Tipo de cliente null debe tratarse como NUEVO")
        void testTipoClienteNull() {
            double total = service.calcularTotal(100, 2, null);
            assertEquals(200, total, 0.01);
        }

        @Test
        @DisplayName("Tipo de cliente vacío debe tratarse como NUEVO")
        void testTipoClienteVacio() {
            double total = service.calcularTotal(100, 2, "");
            assertEquals(200, total, 0.01);
        }
    }

    @Nested
    @DisplayName("Pruebas de descuento adicional por monto")
    class DescuentoAdicionalPorMonto {

        @Test
        @DisplayName("Total mayor a 500 debe recibir descuento adicional de 20")
        void testDescuentoAdicionalAplicado() {
            // 100 * 6 = 600, con 10% descuento = 540, menos 20 = 520
            double total = service.calcularTotal(100, 6, "REGULAR");
            assertEquals(520, total, 0.01);
        }

        @Test
        @DisplayName("Total exactamente 500 no debe recibir descuento adicional")
        void testSinDescuentoAdicionalEnUmbral() {
            // Necesitamos un total de exactamente 500 después del descuento
            // Cliente NUEVO: 100 * 5 = 500 (sin descuento de cliente)
            double total = service.calcularTotal(100, 5, "NUEVO");
            assertEquals(500, total, 0.01);
        }

        @Test
        @DisplayName("Total menor a 500 no debe recibir descuento adicional")
        void testSinDescuentoAdicional() {
            double total = service.calcularTotal(100, 2, "NUEVO");
            assertEquals(200, total, 0.01);
        }

        @Test
        @DisplayName("Cliente VIP con total mayor a 500 debe recibir ambos descuentos")
        void testDescuentosAcumulados() {
            // 100 * 7 = 700, con 20% descuento = 560, menos 20 = 540
            double total = service.calcularTotal(100, 7, "VIP");
            assertEquals(540, total, 0.01);
        }
    }

    @Nested
    @DisplayName("Pruebas de validación de parámetros")
    class ValidacionParametros {

        @Test
        @DisplayName("Precio negativo debe lanzar excepción")
        void testPrecioNegativo() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.calcularTotal(-100, 2, "VIP")
            );
            assertEquals("El precio no puede ser negativo", exception.getMessage());
        }

        @Test
        @DisplayName("Cantidad cero debe lanzar excepción")
        void testCantidadCero() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.calcularTotal(100, 0, "VIP")
            );
            assertEquals("La cantidad debe ser mayor a cero", exception.getMessage());
        }

        @Test
        @DisplayName("Cantidad negativa debe lanzar excepción")
        void testCantidadNegativa() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.calcularTotal(100, -5, "VIP")
            );
            assertEquals("La cantidad debe ser mayor a cero", exception.getMessage());
        }

        @Test
        @DisplayName("Precio cero debe ser válido")
        void testPrecioCero() {
            double total = service.calcularTotal(0, 5, "VIP");
            assertEquals(0, total, 0.01);
        }
    }

    @Nested
    @DisplayName("Pruebas de casos límite")
    class CasosLimite {

        @Test
        @DisplayName("Cantidad de 1 unidad debe funcionar correctamente")
        void testCantidadMinima() {
            double total = service.calcularTotal(100, 1, "VIP");
            assertEquals(80, total, 0.01);
        }

        @Test
        @DisplayName("Precio muy pequeño debe funcionar correctamente")
        void testPrecioMuyPequeno() {
            double total = service.calcularTotal(0.01, 1, "VIP");
            assertEquals(0.008, total, 0.001);
        }

        @Test
        @DisplayName("Cantidad muy grande debe funcionar correctamente")
        void testCantidadMuyGrande() {
            double total = service.calcularTotal(10, 1000, "REGULAR");
            // 10 * 1000 = 10000, con 10% descuento = 9000, menos 20 = 8980
            assertEquals(8980, total, 0.01);
        }

        @Test
        @DisplayName("Total justo por encima de 500 debe recibir descuento adicional")
        void testTotalJustoPorEncimaDeUmbral() {
            // Necesitamos un total de 501 después del descuento de cliente
            // Cliente NUEVO: 100.2 * 5 = 501
            double total = service.calcularTotal(100.2, 5, "NUEVO");
            assertEquals(481, total, 0.01); // 501 - 20 = 481
        }
    }

    @Nested
    @DisplayName("Pruebas de precisión decimal")
    class PrecisionDecimal {

        @Test
        @DisplayName("Cálculo con decimales debe ser preciso")
        void testCalculoConDecimales() {
            double total = service.calcularTotal(99.99, 3, "VIP");
            // 99.99 * 3 = 299.97, con 20% descuento = 239.976
            assertEquals(239.976, total, 0.001);
        }

        @Test
        @DisplayName("Descuento debe calcularse correctamente con decimales")
        void testDescuentoConDecimales() {
            double total = service.calcularTotal(33.33, 2, "REGULAR");
            // 33.33 * 2 = 66.66, con 10% descuento = 59.994
            assertEquals(59.994, total, 0.001);
        }
    }
}