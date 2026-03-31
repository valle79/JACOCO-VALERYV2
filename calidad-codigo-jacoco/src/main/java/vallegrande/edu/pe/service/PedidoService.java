package vallegrande.edu.pe.service;

import vallegrande.edu.pe.model.ConstantesDescuento;
import vallegrande.edu.pe.model.TipoCliente;

/**
 * Servicio para gestionar operaciones relacionadas con pedidos.
 * Refactorizado para mejorar mantenibilidad y separación de responsabilidades.
 */
public class PedidoService {

    /**
     * Calcula el total de un pedido aplicando descuentos según el tipo de cliente.
     * 
     * @param precio Precio unitario del producto
     * @param cantidad Cantidad de productos
     * @param tipoClienteStr Tipo de cliente como String
     * @return Total calculado con descuentos aplicados
     * @throws IllegalArgumentException si los parámetros son inválidos
     */
    public double calcularTotal(double precio, int cantidad, String tipoClienteStr) {
        validarParametros(precio, cantidad);
        
        TipoCliente tipoCliente = TipoCliente.fromString(tipoClienteStr);
        double subtotal = calcularSubtotal(precio, cantidad);
        double totalConDescuentoCliente = aplicarDescuentoCliente(subtotal, tipoCliente);
        double totalFinal = aplicarDescuentoAdicional(totalConDescuentoCliente);
        
        return totalFinal;
    }

    /**
     * Valida que los parámetros de entrada sean correctos.
     */
    private void validarParametros(double precio, int cantidad) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
    }

    /**
     * Calcula el subtotal sin descuentos.
     */
    private double calcularSubtotal(double precio, int cantidad) {
        return precio * cantidad;
    }

    /**
     * Aplica el descuento según el tipo de cliente.
     */
    private double aplicarDescuentoCliente(double subtotal, TipoCliente tipoCliente) {
        double descuento = subtotal * tipoCliente.getPorcentajeDescuento();
        return subtotal - descuento;
    }

    /**
     * Aplica descuento adicional si el total supera el umbral definido.
     */
    private double aplicarDescuentoAdicional(double total) {
        if (total > ConstantesDescuento.UMBRAL_DESCUENTO_ADICIONAL) {
            return total - ConstantesDescuento.MONTO_DESCUENTO_ADICIONAL;
        }
        return total;
    }
}