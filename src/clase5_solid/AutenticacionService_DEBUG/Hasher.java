package clase5_solid.AutenticacionService_DEBUG;

public interface Hasher {
    String hashear(String password);
    boolean verificar(String password, String hash);
}
