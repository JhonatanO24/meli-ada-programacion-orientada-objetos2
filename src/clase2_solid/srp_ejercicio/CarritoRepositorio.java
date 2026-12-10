package clase2_solid.srp_ejercicio;

import java.util.Locale;

public class CarritoRepositorio {

    public void guardar(CarritoDeCompras carrito, double total) {
        if (carrito == null) {
            throw new IllegalArgumentException("El carrito no puede ser nulo.");
        }
        String sql = "INSERT INTO carritos (usuario, total, fecha) VALUES (?, ?, NOW())";
        System.out.println("Conectando a MySQL...");
        System.out.println("Ejecutando: " + sql);
        System.out.printf(
                Locale.US,
                "Carrito guardado para %s con total $%.2f%n",
                carrito.getUsuario().getNombre(),
                total
        );
    }
}
