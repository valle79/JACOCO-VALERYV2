package vallegrande.edu.pe.model;

/**
 * Constantes relacionadas con descuentos y umbrales de negocio.
 * Mejora: Centraliza valores mágicos y facilita mantenimiento.
 */
public final class ConstantesDescuento {
    
    private ConstantesDescuento() {
        throw new UnsupportedOperationException("Clase de constantes no instanciable");
    }

    public static final double UMBRAL_DESCUENTO_ADICIONAL = 500.0;
    public static final double MONTO_DESCUENTO_ADICIONAL = 20.0;
}
