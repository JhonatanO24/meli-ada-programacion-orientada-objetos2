package clase2_solid.srp_ejercicio;

import java.util.Locale;

// Responsabilidad unica: construir la representacion de factura en formato PDF/texto.
public class GeneradorFacturaPDF {

    public String generar(CarritoDeCompras carrito, double subtotal, double impuestos) {
        if (carrito == null) {
            throw new IllegalArgumentException("El carrito no puede ser nulo.");
        }
        StringBuilder pdf = new StringBuilder();
        pdf.append("=== FACTURA ===\n");
        pdf.append("Cliente: ").append(carrito.getUsuario().getNombre()).append("\n");
        pdf.append("Productos:\n");
        for (Producto p : carrito.getItems()) {
            pdf.append(String.format(Locale.US, " - %s: $%.2f%n", p.getNombre(), p.getPrecio()));
        }
        pdf.append(String.format(Locale.US, "Subtotal: $%.2f%n", subtotal));
        pdf.append(String.format(Locale.US, "Impuestos: $%.2f%n", impuestos));
        System.out.println("Generando archivo PDF con la libreria iText...");
        return pdf.toString();
    }
}
