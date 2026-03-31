package vallegrande.edu.pe.model;

/**
 * Enumeración que define los tipos de cliente y sus descuentos asociados.
 * Mejora: Elimina strings mágicos y centraliza la lógica de descuentos.
 */
public enum TipoCliente {
    VIP(0.20),
    REGULAR(0.10),
    NUEVO(0.0);

    private final double porcentajeDescuento;

    TipoCliente(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    /**
     * Convierte un String a TipoCliente de forma segura.
     * @param tipo String con el tipo de cliente
     * @return TipoCliente correspondiente o NUEVO si no se reconoce
     */
    public static TipoCliente fromString(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            return NUEVO;
        }
        try {
            return TipoCliente.valueOf(tipo.toUpperCase());
        } catch (IllegalArgumentException e) {
            return NUEVO;
        }
    }
}
