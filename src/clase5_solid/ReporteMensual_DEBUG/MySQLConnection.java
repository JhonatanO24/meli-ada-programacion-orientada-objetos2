package clase5_solid.ReporteMensual_DEBUG;

import java.util.ArrayList;
import java.util.List;

public class MySQLConnection implements RepositorioVentas {

    private final String host;

    public MySQLConnection(String host) {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("El host no puede estar vacio.");
        }
        this.host = host;
        System.out.println("[MySQL] Abriendo conexion a " + host);
    }

    @Override
    public List<Venta> obtenerVentasPorMes(String mes) {
        System.out.println("[MySQL] Ejecutando: SELECT * FROM ventas WHERE mes = '" + mes + "'");
        List<Venta> ventas = new ArrayList<>();
        ventas.add(new Venta("Cliente A", 1500.00));
        ventas.add(new Venta("Cliente B", 820.50));
        ventas.add(new Venta("Cliente C", 3200.00));
        return ventas;
    }
}
