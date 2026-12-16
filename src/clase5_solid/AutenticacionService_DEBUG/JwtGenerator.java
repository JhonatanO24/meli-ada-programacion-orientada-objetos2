package clase5_solid.AutenticacionService_DEBUG;

public class JwtGenerator implements GeneradorToken {

    private final String secretKey;

    public JwtGenerator(String secretKey) {
        if (secretKey == null || secretKey.isBlank()) {
            throw new IllegalArgumentException("La secretKey no puede estar vacia.");
        }
        this.secretKey = secretKey;
    }

    @Override
    public String generarToken(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("El email no puede estar vacio.");
        }
        System.out.println("[JWT] firmando token con secret real");
        long expiracion = System.currentTimeMillis() + 3600_000L;
        return "jwt." + email + "." + expiracion + "." + secretKey.hashCode();
    }
}
