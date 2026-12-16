package clase5_solid.ReporteMensual_DEBUG;

public class Main {

    public static void main(String[] args) {
        RepositorioVentas repo = new MySQLConnection("localhost");
        GeneradorDocumento pdf = new PDFGenerator();
        EnviadorReporte email = new SendGridEmail("API-KEY-123");

        ReporteMensual reporte = new ReporteMensual(repo, pdf, email);
        reporte.generar("noviembre");
    }
}
