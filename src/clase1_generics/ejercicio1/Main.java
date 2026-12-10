package clase1_generics.ejercicio1;

public class Main {

    public static void main(String[] args) {

        Repositorio<String> tareas = new Repositorio<>();
        System.out.println("Ultimo en tareas vacio (esperado: null) -> " + tareas.ultimo());

        tareas.agregar("Analizar los generics...");
        tareas.agregar("Anotar los cambios");
        tareas.agregar("Preparar la practica");

        System.out.println("Cantidad tareas (esperado: 3) -> " + tareas.cantidad());
        System.out.println("Ultimo tarea (esperado: Preparar la practica) -> " + tareas.ultimo());
        System.out.println("Elemento en indice 1 (esperado: Anotar los cambios) -> " + tareas.obtener(1));

        for (int i = 0; i < tareas.cantidad(); i++) {
            String tarea = tareas.obtener(i);
            System.out.println("  [" + i + "] " + tarea);
        }

        Repositorio<Integer> puntajes = new Repositorio<>();
        puntajes.agregar(85);
        puntajes.agregar(92);
        puntajes.agregar(100);

        System.out.println("Cantidad puntajes (esperado: 3) -> " + puntajes.cantidad());
        System.out.println("Ultimo puntaje (esperado: 100) -> " + puntajes.ultimo());

        int suma = 0;
        for (int i = 0; i < puntajes.cantidad(); i++) {

            int puntaje = puntajes.obtener(i);
            suma += puntaje;
            System.out.println("  [" + i + "] " + puntaje);
        }
        System.out.println("Suma puntajes (esperado: 277) -> " + suma);
    }
}
