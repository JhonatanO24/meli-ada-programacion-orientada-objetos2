package clase5_solid.ReporteMensual_DEBUG;

public class PDFGenerator implements GeneradorDocumento {

    @Override
    public byte[] crear(String contenido) {
        if (contenido == null) {
            throw new IllegalArgumentException("El contenido no puede ser nulo.");
        }
        System.out.println("[PDF] Generando PDF con contenido: " + contenido);
        return contenido.getBytes();
    }
}
