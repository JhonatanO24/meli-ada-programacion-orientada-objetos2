package clase3_open_close_liskov.ProcesadorCompra_DEBUG;

// Efectivo es un MetodoPago valido, pero no implementa ConComprobante porque no emite comprobante digital.
public class Efectivo extends MetodoPago {

    public Efectivo(String referencia) {
        super(referencia);
    }

    @Override
    public void prepararCobro(double monto) {
        System.out.println("Marcando pedido como pago contra entrega");
    }

    @Override
    public boolean procesar(double monto) {
        System.out.printf("Pago en efectivo registrado por %.2f%n", monto);
        return true;
    }
}