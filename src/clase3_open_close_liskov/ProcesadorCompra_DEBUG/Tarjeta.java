package clase3_open_close_liskov.ProcesadorCompra_DEBUG;

public class Tarjeta extends MetodoPago implements ConComprobante {

    private final String numeroEnmascarado;

    public Tarjeta(String referencia, String numeroEnmascarado) {
        super(referencia);
        if (numeroEnmascarado == null || numeroEnmascarado.isBlank()) {
            throw new IllegalArgumentException("El numero enmascarado no puede estar vacio.");
        }
        this.numeroEnmascarado = numeroEnmascarado;
    }

    @Override
    public void prepararCobro(double monto) {
        System.out.println("Validando antifraude para tarjeta");
        System.out.println("Reservando fondos");
    }

    @Override
    public boolean procesar(double monto) {
        System.out.printf("Cobrando a tarjeta %s monto %.2f%n", numeroEnmascarado, monto);
        return true;
    }

    @Override
    public String obtenerComprobante() {
        return "COMPROBANTE-TARJ-" + referencia + "-" + numeroEnmascarado;
    }
}
