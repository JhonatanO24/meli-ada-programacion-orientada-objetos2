package clase1_generics.ejercicio2;

public class MainOrdenable {

    public static void main(String[] args) {
        RepositorioOrdenable<Integer> numeros = new RepositorioOrdenable<>();
        numeros.agregar(42);
        numeros.agregar(-7);
        numeros.agregar(15);
        numeros.agregar(-7);

        System.out.println("Minimo Integer (esperado: -7) -> " + numeros.minimo());

        RepositorioOrdenable<String> palabras = new RepositorioOrdenable<>();
        palabras.agregar("java");
        palabras.agregar("Generics");
        palabras.agregar("colecciones");

        System.out.println("Minimo String (esperado: Generics) -> " + palabras.minimo());
    }
}
