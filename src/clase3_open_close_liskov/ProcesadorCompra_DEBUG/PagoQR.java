package clase3_open_close_liskov.ProcesadorCompra_DEBUG;

public class PagoQR extends MetodoPago implements ConComprobante {

    private final String codigoQR;

    public PagoQR(String referencia, String codigoQR) {
        super(referencia);
        if (codigoQR == null || codigoQR.isBlank()) {
            throw new IllegalArgumentException("El codigo QR no puede estar vacio.");
        }
        this.codigoQR = codigoQR;
    }

    @Override
    public void prepararCobro(double monto) {
        System.out.println("Enviando QR al cliente");
        System.out.println("Esperando confirmacion del banco");
    }

    @Override
    public boolean procesar(double monto) {
        System.out.printf("Generando QR %s para cobrar %.2f%n", codigoQR, monto);
        return true;
    }

    @Override
    public String obtenerComprobante() {
        return "COMPROBANTE-QR-" + referencia + "-" + codigoQR;
    }
}