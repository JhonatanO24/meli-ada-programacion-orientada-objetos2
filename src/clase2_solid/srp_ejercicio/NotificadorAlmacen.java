package clase2_solid.srp_ejercicio;

public class NotificadorAlmacen {

    public void notificarPreparacion(CarritoDeCompras carrito) {
        if (carrito == null) {
            throw new IllegalArgumentException("El carrito no puede ser nulo.");
        }
        System.out.println("Llamando a API del almacen...");
        System.out.println("POST /almacen/preparar-pedido");
        System.out.println("Items a preparar: " + carrito.getItems().size());
        System.out.println("Almacen notificado, iniciando preparacion");
    }
}
