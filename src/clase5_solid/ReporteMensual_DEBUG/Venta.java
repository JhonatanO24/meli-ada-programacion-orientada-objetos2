package clase5_solid.ReporteMensual_DEBUG;

public class Venta {

    private String cliente;
    private double monto;

    public Venta(String cliente, double monto) {
        this.cliente = cliente;
        this.monto = monto;
    }

    public String getCliente() {
        return cliente;
    }

    public double getMonto() {
        return monto;
    }
}
