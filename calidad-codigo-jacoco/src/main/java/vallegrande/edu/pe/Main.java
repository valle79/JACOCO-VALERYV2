package vallegrande.edu.pe;

import vallegrande.edu.pe.service.PedidoService;

/**
 * Clase principal para demostrar el uso del sistema de pedidos.
 */
public class Main {
    
    public static void main(String[] args) {
        PedidoService pedidoService = new PedidoService();
        
        System.out.println("=== Sistema de Gestión de Pedidos ===\n");
        
        // Ejemplo 1: Cliente VIP
        double totalVIP = pedidoService.calcularTotal(100, 3, "VIP");
        System.out.println("Cliente VIP - Total: $" + totalVIP);
        
        // Ejemplo 2: Cliente Regular
        double totalRegular = pedidoService.calcularTotal(100, 2, "REGULAR");
        System.out.println("Cliente Regular - Total: $" + totalRegular);
        
        // Ejemplo 3: Cliente Nuevo
        double totalNuevo = pedidoService.calcularTotal(50, 5, "NUEVO");
        System.out.println("Cliente Nuevo - Total: $" + totalNuevo);
        
        // Ejemplo 4: Con descuento adicional
        double totalConDescuentoAdicional = pedidoService.calcularTotal(100, 7, "VIP");
        System.out.println("Cliente VIP (descuento adicional) - Total: $" + totalConDescuentoAdicional);
    }
}