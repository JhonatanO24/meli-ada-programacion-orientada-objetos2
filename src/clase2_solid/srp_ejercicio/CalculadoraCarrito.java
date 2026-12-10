package clase2_solid.srp_ejercicio;

// Responsabilidad unica: calcular subtotal con descuento e impuestos del carrito.
public class CalculadoraCarrito {

    private static final double TASA_IMPUESTO = 0.19;
    private double descuentoAplicado = 0.0;

    public boolean aplicarDescuento(String codigo) {
        if (codigo == null) {
            System.out.println("Codigo de descuento invalido");
            return false;
        }

        String normalizado = codigo.trim().toUpperCase();
        if ("BLACKFRIDAY".equals(normalizado)) {
            descuentoAplicado = 0.30;
            return true;
        } else if ("NAVIDAD".equals(normalizado)) {
            descuentoAplicado = 0.20;
            return true;
        } else if ("CYBER".equals(normalizado)) {
            descuentoAplicado = 0.15;
            return true;
        } else {
            System.out.println("Codigo de descuento invalido");
            return false;
        }
    }

    public double getDescuentoAplicado() {
        return descuentoAplicado;
    }

    public double calcularTotal(CarritoDeCompras carrito) {
        if (carrito == null) {
            throw new IllegalArgumentException("El carrito no puede ser nulo.");
        }
        double subtotal = 0.0;
        for (Producto p : carrito.getItems()) {
            subtotal += p.getPrecio();
        }
        return subtotal * (1.0 - descuentoAplicado);
    }

    public double calcularImpuestos(CarritoDeCompras carrito) {
        return calcularTotal(carrito) * TASA_IMPUESTO;
    }
}
