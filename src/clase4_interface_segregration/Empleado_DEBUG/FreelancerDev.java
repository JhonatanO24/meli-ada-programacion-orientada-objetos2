package clase4_interface_segregration.Empleado_DEBUG;

public class FreelancerDev implements Trabajador, Facturable {

    private final String nombre;

    public FreelancerDev(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " trabaja por entregables");
    }

    @Override
    public void facturar() {
        System.out.println(nombre + " emite factura por el trabajo entregado");
    }
}
