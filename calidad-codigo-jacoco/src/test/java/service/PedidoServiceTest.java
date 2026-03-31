package service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import vallegrande.edu.pe.service.PedidoService;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Pruebas del Servicio de Pedidos")
public class PedidoServiceTest {

    private PedidoService service;

    @BeforeEach
    public void setUp() {
        service = new PedidoService();
    }

    // ========== PRUEBAS DE FUNCIONAMIENTO BÁSICO ==========

    @Test
    @DisplayName("Debe calcular correctamente para cliente VIP")
    public void testClienteVIP() {
        double total = service.calcularTotal(100, 2, "VIP");
        assertEquals(160, total);
    }

    @Test
    @DisplayName("Debe calcular correctamente para cliente REGULAR")
    public void testClienteRegular() {
        double total = service.calcularTotal(100, 2, "REGULAR");
        assertEquals(180, total);
    }

    @Test
    @DisplayName("Debe calcular sin descuento para tipo de cliente desconocido")
    public void testSinDescuento() {
        double total = service.calcularTotal(100, 2, "OTRO");
        assertEquals(200, total);
    }

    @Test
    @DisplayName("Debe aplicar descuento adicional cuando total supera 500")
    public void testDescuentoAdicional() {
        double total = service.calcularTotal(100, 6, "REGULAR");
        assertEquals(520, total);
    }

    // ========== PRUEBAS DE DESCUENTOS ADICIONALES ==========

    @Test
    @DisplayName("Debe aplicar descuento adicional para cliente VIP con gran cantidad")
    public void testDescuentoAdicionalVIP() {
        double total = service.calcularTotal(100, 7, "VIP");
        // 100 * 7 = 700
        // Con descuento VIP 20%: 700 - (700 * 0.20) = 560
        // Descuento adicional (por > 500): 560 - 20 = 540
        assertEquals(540, total);
    }

    @Test
    @DisplayName("No debe aplicar descuento adicional si total es exactamente 500")
    public void testNoDescuentoAdicionalEn500() {
        // Necesitamos un precio y cantidad que den exactamente 500 antes de descuentos
        double total = service.calcularTotal(100, 5, "NUEVO");
        // 100 * 5 = 500 (no > 500)
        assertEquals(500, total);
    }

    @Test
    @DisplayName("Debe aplicar descuento adicional si total es mayor a 500")
    public void testDescuentoAdicionalMayorA500() {
        double total = service.calcularTotal(100, 5, "VIP");
        // 100 * 5 = 500
        // Con descuento VIP 20%: 500 - (500 * 0.20) = 400
        // No supera 500, así que no hay descuento adicional
        assertEquals(400, total);
        
        // Otro caso: mayor a 500
        total = service.calcularTotal(100, 6, "NUEVO");
        // 100 * 6 = 600 (> 500)
        // Sin descuento cliente: 600
        // Descuento adicional: 600 - 20 = 580
        assertEquals(580, total);
    }

    // ========== PRUEBAS DE CASOS LÍMITE ==========

    @Test
    @DisplayName("Debe calcular correctamente con precio decimal")
    public void testPrecioDecimal() {
        double total = service.calcularTotal(50.5, 2, "VIP");
        // 50.5 * 2 = 101
        // Con descuento VIP 20%: 101 - (101 * 0.20) = 80.8
        assertEquals(80.8, total, 0.01);
    }

    @Test
    @DisplayName("Debe calcular correctamente con cantidad = 1")
    public void testCantidadUnitaria() {
        double total = service.calcularTotal(100, 1, "REGULAR");
        // 100 * 1 = 100
        // Con descuento REGULAR 10%: 100 - (100 * 0.10) = 90
        assertEquals(90, total);
    }

    @Test
    @DisplayName("Debe calcular correctamente con precio muy bajo")
    public void testPrecioMuyBajo() {
        double total = service.calcularTotal(0.01, 1, "VIP");
        // 0.01 * 1 = 0.01
        // Con descuento VIP 20%: 0.01 - (0.01 * 0.20) = 0.008
        assertEquals(0.008, total, 0.0001);
    }

    @Test
    @DisplayName("Debe calcular correctamente con grandes cantidades")
    public void testCantidadLarge() {
        double total = service.calcularTotal(10, 100, "REGULAR");
        // 10 * 100 = 1000
        // Con descuento REGULAR 10%: 1000 - (1000 * 0.10) = 900
        // Descuento adicional (por > 500): 900 - 20 = 880
        assertEquals(880, total);
    }

    // ========== PRUEBAS DE EXCEPCIONES - PRECIO INVÁLIDO ==========

    @Test
    @DisplayName("Debe lanzar excepción si precio es 0")
    public void testPrecioZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(0, 5, "VIP")
        );
        assertEquals("El precio debe ser mayor a 0", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si precio es negativo")
    public void testPrecioNegativo() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(-100, 5, "VIP")
        );
        assertEquals("El precio debe ser mayor a 0", exception.getMessage());
    }

    // ========== PRUEBAS DE EXCEPCIONES - CANTIDAD INVÁLIDA ==========

    @Test
    @DisplayName("Debe lanzar excepción si cantidad es 0")
    public void testCantidadCero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(100, 0, "VIP")
        );
        assertEquals("La cantidad debe ser mayor a 0", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepción si cantidad es negativa")
    public void testCantidadNegativa() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(100, -5, "VIP")
        );
        assertEquals("La cantidad debe ser mayor a 0", exception.getMessage());
    }

    // ========== PRUEBAS DE EXCEPCIONES - TIPO DE CLIENTE INVÁLIDO ==========

    @Test
    @DisplayName("Debe lanzar excepción si tipoCliente es null")
    public void testTipoClienteNull() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> service.calcularTotal(100, 5, null)
        );
        assertEquals("El tipo de cliente no puede ser nulo", exception.getMessage());
    }

    @Test
    @DisplayName("Debe manejar tipoCliente vacío tratándolo como NUEVO")
    public void testTipoClienteVacio() {
        double total = service.calcularTotal(100, 2, "");
        // String vacío se convierte a NUEVO (sin descuento)
        assertEquals(200, total);
    }

    @Test
    @DisplayName("Debe manejar tipoCliente con espacios tratándolo como NUEVO")
    public void testTipoClienteEspacios() {
        double total = service.calcularTotal(100, 2, "   ");
        // String de espacios se convierte a NUEVO (sin descuento)
        assertEquals(200, total);
    }

    @Test
    @DisplayName("Debe ser insensible a mayúsculas en tipoCliente")
    public void testTipoClienteMinusculas() {
        double total1 = service.calcularTotal(100, 2, "vip");
        double total2 = service.calcularTotal(100, 2, "VIP");
        double total3 = service.calcularTotal(100, 2, "ViP");
        assertEquals(total1, total2);
        assertEquals(total2, total3);
        assertEquals(160, total1);
    }

    // ========== PRUEBAS DE COMBINACIONES ==========

    @Test
    @DisplayName("Debe aplicar correctamente descuentos VIP + adicional")
    public void testComboVIPconDescuentoAdicional() {
        double total = service.calcularTotal(125, 5, "VIP");
        // 125 * 5 = 625
        // Con descuento VIP 20%: 625 - (625 * 0.20) = 500
        // No supera 500 (es exactamente 500), así que no hay descuento adicional
        assertEquals(500, total);
    }

    @Test
    @DisplayName("Debe aplicar correctamente descuentos REGULAR + adicional")
    public void testComboREGULARconDescuentoAdicional() {
        double total = service.calcularTotal(200, 3, "REGULAR");
        // 200 * 3 = 600
        // Con descuento REGULAR 10%: 600 - (600 * 0.10) = 540
        // Descuento adicional (por > 500): 540 - 20 = 520
        assertEquals(520, total);
    }
}