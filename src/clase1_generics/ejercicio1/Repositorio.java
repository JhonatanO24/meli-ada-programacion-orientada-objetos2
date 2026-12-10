package clase1_generics.ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Repositorio<T> {

    private final List<T> elementos = new ArrayList<>();

    public void agregar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo.");
        }
        elementos.add(elemento);
    }

    public T obtener(int i) {
        if (i < 0 || i >= elementos.size()) {
            throw new IndexOutOfBoundsException(
                    "Indice fuera de rango: " + i + " (cantidad actual: " + elementos.size() + ")"
            );
        }
        return elementos.get(i);
    }

    public int cantidad() {
        return elementos.size();
    }

    public T ultimo() {
        if (elementos.isEmpty()) {
            return null;
        }

        return elementos.get(elementos.size() - 1);
    }
}
