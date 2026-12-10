package clase3_open_close_liskov.ProcesadorCompra_DEBUG;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ProcesadorCompra procesador = new ProcesadorCompra();

        List<MetodoPago> pagos = new ArrayList<>();
        pagos.add(new Tarjeta("REF-001", "**** **** **** 1234"));
        pagos.add(new Efectivo("REF-002"));
        pagos.add(new PagoQR("REF-003", "QR-ABCD-1234"));

        for (int i = 0; i < pagos.size(); i++) {
            System.out.println("\n--- Pago " + (i + 1) + " ---");
            procesador.cobrar(pagos.get(i), 150.0);
        }

        System.out.println("\n--- Reporte final ---");
        for (MetodoPago m : pagos) {
            if (m instanceof ConComprobante conComprobante) {
                System.out.println("Ref " + m.getReferencia() + " -> " + conComprobante.obtenerComprobante());
            } else {
                System.out.println("Ref " + m.getReferencia() + " -> sin comprobante digital");
            }
        }
    }
}
