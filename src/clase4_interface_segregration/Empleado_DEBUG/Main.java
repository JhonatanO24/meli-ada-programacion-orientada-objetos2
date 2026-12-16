package clase4_interface_segregration.Empleado_DEBUG;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Desarrollador carla = new Desarrollador("Carla");
        Jefe marcelo = new Jefe("Marcelo");
        FreelancerDev jose = new FreelancerDev("Jose");

        List<Trabajador> trabajadores = List.of(carla, marcelo, jose);
        System.out.println("--- Todos trabajan (esperado: 3 salidas, 0 errores) ---");
        for (Trabajador t : trabajadores) {
            t.trabajar();
        }

        List<Asalariado> asalariados = List.of(carla, marcelo);
        System.out.println("\n--- Reciben salario (esperado: Carla y Marcelo) ---");
        for (Asalariado a : asalariados) {
            a.recibirSalario();
        }

        List<GestorEquipo> gestores = List.of(marcelo);
        System.out.println("\n--- Aprueban gastos (esperado: Marcelo) ---");
        for (GestorEquipo g : gestores) {
            g.aprobarGastos();
        }

        List<Facturable> facturables = List.of(jose);
        System.out.println("\n--- Facturan (esperado: Jose) ---");
        for (Facturable f : facturables) {
            f.facturar();
        }
    }
}