package vallegrande.edu.pe.service;

/**
 * Servicio para cálculo de totales de pedidos con descuentos según tipo de cliente
 */
public class PedidoService {

    // Constantes
    private static final double MONTO_MINIMO_DESCUENTO_ADICIONAL = 500.0;
    private static final double DESCUENTO_ADICIONAL = 20.0;

    /**
     * Calcula el total de un pedido aplicando descuentos según el tipo de cliente
     * y descuentos adicionales si aplica.
     *
     * @param precio Precio unitario del producto (debe ser > 0)
     * @param cantidad Cantidad de productos (debe ser > 0)
     * @param tipoCliente Tipo de cliente (VIP, REGULAR, NUEVO)
     * @return Total del pedido con descuentos aplicados
     * @throws IllegalArgumentException si precio o cantidad son inválidos
     */
    public double calcularTotal(double precio, int cantidad, String tipoCliente) 
            throws IllegalArgumentException {
        
        // Validaciones
        validarEntrada(precio, cantidad, tipoCliente);

        // Obtener tipo de cliente (convertir de String a enum)
        TipoCliente cliente = TipoCliente.fromString(tipoCliente);

        // Calcular subtotal
        double total = precio * cantidad;

        // Aplicar descuento por tipo de cliente
        total = aplicarDescuentoCliente(total, cliente);

        // Aplicar descuento adicional si el total supera el mínimo
        total = aplicarDescuentoAdicional(total);

        return total;
    }

    /**
     * Valida que los parámetros de entrada sean correctos
     */
    private void validarEntrada(double precio, int cantidad, String tipoCliente) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        if (tipoCliente == null) {
            throw new IllegalArgumentException("El tipo de cliente no puede ser nulo");
        }
    }

    /**
     * Aplica el descuento correspondiente según el tipo de cliente
     */
    private double aplicarDescuentoCliente(double total, TipoCliente cliente) {
        double descuento = cliente.getDescuento();
        return total - (total * descuento);
    }

    /**
     * Aplica descuento adicional si el total supera el mínimo establecido
     */
    private double aplicarDescuentoAdicional(double total) {
        if (total > MONTO_MINIMO_DESCUENTO_ADICIONAL) {
            return total - DESCUENTO_ADICIONAL;
        }
        return total;
    }
}