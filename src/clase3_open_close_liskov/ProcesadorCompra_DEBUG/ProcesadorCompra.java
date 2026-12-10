package clase3_open_close_liskov.ProcesadorCompra_DEBUG;

// Cerrado a modificacion al agregar nuevos MetodoPago: ya no depende de cadenas "tipo" ni if/else if.
public class ProcesadorCompra {

    public void cobrar(MetodoPago metodo, double monto) {
        if (metodo == null) {
            throw new IllegalArgumentException("El metodo de pago no puede ser nulo.");
        }
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }

        metodo.prepararCobro(monto);

        boolean exito = metodo.procesar(monto);
        if (!exito) {
            System.out.println("Pago fallido");
            return;
        }

        if (metodo instanceof ConComprobante conComprobante) {
            System.out.println("Comprobante generado: " + conComprobante.obtenerComprobante());
        } else {
            System.out.println("Metodo sin comprobante digital");
        }
    }
}
