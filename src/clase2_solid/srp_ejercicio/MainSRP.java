package clase2_solid.srp_ejercicio;

import java.util.Locale;

public class MainSRP {

    public static void main(String[] args) {
        Usuario u = new Usuario("Ana Torres", "ana@mail.com");
        CarritoDeCompras carrito = new CarritoDeCompras(u);

        carrito.agregarProducto(new Producto("Mouse", 25.50));
        carrito.agregarProducto(new Producto("Teclado", 45.00));
        carrito.agregarProducto(new Producto("Monitor", 320.00));

        CalculadoraCarrito calculadora = new CalculadoraCarrito();
        calculadora.aplicarDescuento("BLACKFRIDAY");

        double total = calculadora.calcularTotal(carrito);
        double impuestos = calculadora.calcularImpuestos(carrito);

        // Salida esperada con Locale.US: Total: $273.35 | Impuestos: $51.94
        System.out.printf(Locale.US, "Total: $%.2f%n", total);
        System.out.printf(Locale.US, "Impuestos: $%.2f%n", impuestos);

        CarritoRepositorio repositorio = new CarritoRepositorio();
        NotificadorEmail notificadorEmail = new NotificadorEmail();
        GeneradorFacturaPDF generadorFactura = new GeneradorFacturaPDF();
        NotificadorAlmacen notificadorAlmacen = new NotificadorAlmacen();

        repositorio.guardar(carrito, total);
        notificadorEmail.enviarConfirmacionCompra(u, total);
        System.out.println(generadorFactura.generar(carrito, total, impuestos));
        notificadorAlmacen.notificarPreparacion(carrito);
    }
}
