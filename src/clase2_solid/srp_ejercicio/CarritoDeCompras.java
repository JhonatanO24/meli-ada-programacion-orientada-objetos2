package clase2_solid.srp_ejercicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * EJERCICIO SRP — PRIMER RETO (DEBUG)
 *
 * Esta clase funciona. Compila. No tiene bugs de sintaxis.
 * Pero tiene un bug de DISEÑO: viola el principio Single Responsibility.
 *
 * Su tarea en grupo:
 *   1) Lean la clase completa con calma.
 *   2) Listen las responsabilidades distintas que viven acá adentro.
 *   3) Agrupen los métodos según a qué responsabilidad pertenecen.
 *   4) Propongan los nombres de las clases nuevas en las que separarían esta.
 *
 * No tienen que escribir el refactor completo. Solo el diagnóstico.
 */
public class CarritoDeCompras {

    private final List<Producto> items = new ArrayList<>();
    private final Usuario usuario;

    public CarritoDeCompras(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }
        this.usuario = usuario;
    }

    public void agregarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        items.add(producto);
    }

    public void quitarProducto(Producto producto) {
        items.remove(producto);
    }

    public List<Producto> getItems() {
        return Collections.unmodifiableList(items);
    }

    public Usuario getUsuario() {
        return usuario;
    }
}
