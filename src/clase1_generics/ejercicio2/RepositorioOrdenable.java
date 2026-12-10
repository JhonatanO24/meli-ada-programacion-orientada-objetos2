package clase1_generics.ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class RepositorioOrdenable<T extends Comparable<T>> {
    private final List<T> elementos = new ArrayList<>();

    public void agregar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo.");
        }
        elementos.add(elemento);
    }

    public int cantidad() {
        return elementos.size();
    }

    public T minimo() {
        if (elementos.isEmpty()) {
            throw new IllegalStateException("No se puede calcular el minimo en un repositorio vacio.");
        }

        T menor = elementos.get(0);
        for (int i = 1; i < elementos.size(); i++) {
            T actual = elementos.get(i);
            if (actual.compareTo(menor) < 0) {
                menor = actual;
            }
        }
        return menor;
    }
}

