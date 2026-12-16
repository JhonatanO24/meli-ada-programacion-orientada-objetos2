package clase5_solid.ReporteMensual_DEBUG;

public class SendGridEmail implements EnviadorReporte {

    private final String apiKey;

    public SendGridEmail(String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalArgumentException("El apiKey no puede estar vacio.");
        }
        this.apiKey = apiKey;
        System.out.println("[SendGrid] Inicializando con API key " + apiKey);
    }

    @Override
    public void enviar(String destinatario, byte[] archivo) {
        if (destinatario == null || destinatario.isBlank()) {
            throw new IllegalArgumentException("El destinatario no puede estar vacio.");
        }
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo.");
        }
        System.out.println("[SendGrid] Enviando correo a " + destinatario + " con adjunto de " + archivo.length + " bytes");
    }
}
