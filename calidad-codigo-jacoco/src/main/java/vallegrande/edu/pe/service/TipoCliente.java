package vallegrande.edu.pe.service;

/**
 * Enumeración que define los tipos de cliente disponibles en el sistema
 */
public enum TipoCliente {
    VIP(0.20),           // Descuento del 20%
    REGULAR(0.10),       // Descuento del 10%
    NUEVO(0.0);          // Sin descuento

    private final double descuento;

    TipoCliente(double descuento) {
        this.descuento = descuento;
    }

    public double getDescuento() {
        return descuento;
    }

    /**
     * Convierte un string a TipoCliente
     * @param tipo String del tipo de cliente
     * @return TipoCliente correspondiente, o NUEVO si no existe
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
