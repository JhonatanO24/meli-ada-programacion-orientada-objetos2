package clase4_interface_segregration.Empleado_DEBUG;

public class Jefe implements Trabajador, Asalariado, ControlHorario, GestorEquipo {

    private final String nombre;

    public Jefe(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " revisa el roadmap");
    }

    @Override
    public void recibirSalario() {
        System.out.println(nombre + " recibe su salario mensual");
    }

    @Override
    public void registrarEntrada() {
        System.out.println(nombre + " registra entrada a las 8:30");
    }

    @Override
    public void aprobarGastos() {
        System.out.println(nombre + " aprueba los gastos del equipo");
    }

    @Override
    public void asignarTareas() {
        System.out.println(nombre + " asigna tareas al equipo");
    }
}
