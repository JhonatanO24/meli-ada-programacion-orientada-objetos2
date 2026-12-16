package clase5_solid.AutenticacionService_DEBUG;

public class Main {

    public static void main(String[] args) {
        Hasher hasher = new BCryptHasher();
        GeneradorToken generadorToken = new JwtGenerator("super-secret-key-no-compartir");

        String hashGuardado = hasher.hashear("hola1234");
        Usuario usuario = new Usuario("ana@mail.com", hashGuardado);

        AutenticacionService auth = new AutenticacionService(hasher, generadorToken);
        String token = auth.login(usuario, "hola1234");

        System.out.println("Token generado: " + token);
    }
}
