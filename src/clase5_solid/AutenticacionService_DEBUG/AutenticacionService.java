package clase5_solid.AutenticacionService_DEBUG;

public class AutenticacionService {

    private final Hasher hasher;
    private final GeneradorToken generadorToken;

    public AutenticacionService(Hasher hasher, GeneradorToken generadorToken) {
        if (hasher == null || generadorToken == null) {
            throw new IllegalArgumentException("Las dependencias no pueden ser nulas.");
        }
        this.hasher = hasher;
        this.generadorToken = generadorToken;
    }

    public String login(Usuario usuario, String passwordIngresada) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }
        boolean passwordCorrecta = hasher.verificar(passwordIngresada, usuario.getPasswordHash());

        if (!passwordCorrecta) {
            throw new RuntimeException("Credenciales invalidas");
        }

        return generadorToken.generarToken(usuario.getEmail());
    }
}
