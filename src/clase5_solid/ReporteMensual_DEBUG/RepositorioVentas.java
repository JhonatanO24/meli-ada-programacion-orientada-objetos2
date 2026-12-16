package clase5_solid.ReporteMensual_DEBUG;

import java.util.List;

public interface RepositorioVentas {
    List<Venta> obtenerVentasPorMes(String mes);
}
