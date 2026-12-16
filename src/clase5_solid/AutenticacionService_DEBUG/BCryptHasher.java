package clase5_solid.AutenticacionService_DEBUG;

public class BCryptHasher implements Hasher {

    @Override
    public String hashear(String password) {
        if (password == null) {
            throw new IllegalArgumentException("El password no puede ser nulo.");
        }
        System.out.println("[BCrypt] hasheando (algoritmo real, costoso en CPU)");
        return "bcrypt$10$" + Integer.toHexString(password.hashCode());
    }

    @Override
    public boolean verificar(String password, String hash) {
        if (password == null || hash == null) {
            return false;
        }
        System.out.println("[BCrypt] verificando con BCrypt real");
        String esperado = "bcrypt$10$" + Integer.toHexString(password.hashCode());
        return esperado.equals(hash);
    }
}
