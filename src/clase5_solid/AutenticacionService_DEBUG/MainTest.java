package clase5_solid.AutenticacionService_DEBUG;

public class MainTest {

    static class HasherFake implements Hasher {
        @Override
        public String hashear(String password) {
            return "fake-hash-" + password;
        }

        @Override
        public boolean verificar(String password, String hash) {
            return true;
        }
    }

    static class TokenGeneratorFake implements GeneradorToken {
        private int llamadas = 0;

        @Override
        public String generarToken(String email) {
            llamadas++;
            return "TOKEN_TEST";
        }

        public int getLlamadas() {
            return llamadas;
        }
    }

    public static void main(String[] args) {
        HasherFake hasherFake = new HasherFake();
        TokenGeneratorFake tokenFake = new TokenGeneratorFake();

        Usuario usuario = new Usuario("test@mail.com", hasherFake.hashear("cualquiera"));
        AutenticacionService auth = new AutenticacionService(hasherFake, tokenFake);

        String token = auth.login(usuario, "cualquiera");

        if (!"TOKEN_TEST".equals(token)) {
            throw new AssertionError("Se esperaba TOKEN_TEST pero llego: " + token);
        }
        if (tokenFake.getLlamadas() != 1) {
            throw new AssertionError("Se esperaba 1 llamada pero fueron: " + tokenFake.getLlamadas());
        }

        System.out.println("[OK]");
    }
}
