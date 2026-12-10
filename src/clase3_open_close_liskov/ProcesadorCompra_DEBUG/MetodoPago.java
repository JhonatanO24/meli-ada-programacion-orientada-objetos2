package clase3_open_close_liskov.ProcesadorCompra_DEBUG;

// Clase abstracta base: define el estado comun (referencia) y el ciclo de pago
// sin asumir que todo metodo de pago emite comprobante.
public abstract class MetodoPago {

    protected final String referencia;

    public MetodoPago(String referencia) {
        if (referencia == null || referencia.isEmpty()) {
            throw new IllegalArgumentException("La referencia no puede estar vacia.");
        }
        this.referencia = referencia;
    }

    public String getReferencia() {
        return referencia;
    }

    // Cada metodo de pago sabe como preparar el cobro antes de procesar.
    public abstract void prepararCobro(double monto);

    // Ejecuta el cobro propiamente dicho.
    public abstract boolean procesar(double monto);
}