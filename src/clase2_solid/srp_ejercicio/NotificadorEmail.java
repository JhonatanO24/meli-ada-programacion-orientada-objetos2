package clase2_solid.srp_ejercicio;

import java.util.Locale;

// Responsabilidad unica: enviar notificaciones por correo electronico.
public class NotificadorEmail {

    public void enviarConfirmacionCompra(Usuario usuario, double total) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }
        String asunto = "Confirmacion de tu compra";
        String cuerpo = String.format(
                Locale.US,
                "Hola %s, gracias por tu compra. Total: $%.2f",
                usuario.getNombre(),
                total
        );
        System.out.println("Conectando a Gmail API...");
        System.out.println("Enviando email a " + usuario.getEmail());
        System.out.println("Asunto: " + asunto);
        System.out.println("Cuerpo: " + cuerpo);
    }
}
