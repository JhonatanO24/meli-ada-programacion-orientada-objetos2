package clase3_open_close_liskov.ProcesadorCompra_DEBUG;

// Contrato separado para quienes generan comprobante, evitando forzarlo en Efectivo.
public interface ConComprobante {
    String obtenerComprobante();
}
