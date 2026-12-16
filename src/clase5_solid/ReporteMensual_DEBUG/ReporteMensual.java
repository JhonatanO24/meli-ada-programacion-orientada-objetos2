package clase5_solid.ReporteMensual_DEBUG;

import java.util.List;
import java.util.Locale;

public class ReporteMensual {

    private final RepositorioVentas repositorioVentas;
    private final GeneradorDocumento generadorDocumento;
    private final EnviadorReporte enviadorReporte;

    public ReporteMensual(
            RepositorioVentas repositorioVentas,
            GeneradorDocumento generadorDocumento,
            EnviadorReporte enviadorReporte
    ) {
        if (repositorioVentas == null || generadorDocumento == null || enviadorReporte == null) {
            throw new IllegalArgumentException("Las dependencias no pueden ser nulas.");
        }
        this.repositorioVentas = repositorioVentas;
        this.generadorDocumento = generadorDocumento;
        this.enviadorReporte = enviadorReporte;
    }

    public void generar(String mes) {
        if (mes == null || mes.isBlank()) {
            throw new IllegalArgumentException("El mes no puede estar vacio.");
        }

        List<Venta> ventas = repositorioVentas.obtenerVentasPorMes(mes);
        double total = 0.0;
        for (Venta v : ventas) {
            if (v != null) {
                total += v.getMonto();
            }
        }

        String contenido = String.format(Locale.US, "Reporte de %s%nTotal ventas: %.2f", mes, total);
        byte[] archivo = generadorDocumento.crear(contenido);
        enviadorReporte.enviar("ceo@empresa.com", archivo);
    }
}
