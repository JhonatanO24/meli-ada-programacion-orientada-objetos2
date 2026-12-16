package clase4_interface_segregration.Empleado_DEBUG;

public class Desarrollador implements Trabajador, Asalariado, ControlHorario {

    private final String nombre;

    public Desarrollador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " esta escribiendo codigo");
    }

    @Override
    public void recibirSalario() {
        System.out.println(nombre + " recibe su salario mensual");
    }

    @Override
    public void registrarEntrada() {
        System.out.println(nombre + " registra entrada a las 9:00");
    }
}
