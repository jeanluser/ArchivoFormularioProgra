import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Componente visual de tipo tabla (JTable). Las columnas se guardan como
 * un único texto separado por comas, por ejemplo: "Nombre,DNI,Telefono".
 */
public class ComponenteTabla extends ComponenteVisual {

    private String columnas;

    public ComponenteTabla(String nombre, int x, int y, int ancho, int alto, String columnas) {
        super(nombre, x, y, ancho, alto);
        this.columnas = (columnas == null || columnas.trim().isEmpty()) ? "Columna1,Columna2" : columnas;
    }

    private String[] obtenerArregloColumnas() {
        String[] partes = columnas.split(",");
        for (int i = 0; i < partes.length; i++) {
            partes[i] = partes[i].trim();
        }
        return partes;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.TABLA;
    }

    @Override
    public JComponent crearSwing() {
        DefaultTableModel modelo = new DefaultTableModel(obtenerArregloColumnas(), 3);
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(x, y, ancho, alto);
        return scroll;
    }

    @Override
    public String getExtra() {
        return columnas;
    }

    @Override
    public void setExtra(String extra) {
        this.columnas = (extra == null || extra.trim().isEmpty()) ? "Columna1" : extra;
    }

    @Override
    public String generarCodigoJava(String nombreVariable) {
        String[] partes = obtenerArregloColumnas();
        StringBuilder arreglo = new StringBuilder();
        for (int i = 0; i < partes.length; i++) {
            arreglo.append("\"").append(partes[i]).append("\"");
            if (i < partes.length - 1) {
                arreglo.append(", ");
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("String[] columnas").append(nombreVariable).append(" = {").append(arreglo).append("};\n");
        sb.append("DefaultTableModel modelo").append(nombreVariable).append(" = new DefaultTableModel(columnas")
                .append(nombreVariable).append(", 0);\n");
        sb.append("JTable ").append(nombreVariable).append(" = new JTable(modelo").append(nombreVariable).append(");\n");
        sb.append("JScrollPane scroll").append(nombreVariable).append(" = new JScrollPane(")
                .append(nombreVariable).append(");\n");
        sb.append("scroll").append(nombreVariable).append(".setBounds(").append(x).append(", ").append(y)
                .append(", ").append(ancho).append(", ").append(alto).append(");\n");
        sb.append("panel.add(scroll").append(nombreVariable).append(");\n");
        return sb.toString();
    }
}
