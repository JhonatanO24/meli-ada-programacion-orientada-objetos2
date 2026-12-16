package clase5_solid.ReporteMensual_DEBUG;

import java.util.List;

public class MainFakeTest {

    public static void main(String[] args) {
        RepositorioVentas repoFake = mes -> List.of(
                new Venta("Prueba 1", 100.00),
                new Venta("Prueba 2", 50.50)
        );
        GeneradorDocumento docFake = contenido -> contenido.getBytes();
        EnviadorReporte emailFake = (destinatario, archivo) ->
                System.out.println("[FAKE EMAIL] Enviado a " + destinatario + " (" + archivo.length + " bytes)");

        ReporteMensual reportePrueba = new ReporteMensual(repoFake, docFake, emailFake);
        reportePrueba.generar("diciembre");
    }
}
