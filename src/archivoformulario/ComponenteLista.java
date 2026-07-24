import javax.swing.JComponent;
import javax.swing.JList;
import javax.swing.JScrollPane;

/**
 * Componente visual de tipo lista (JList). Los elementos se guardan como
 * un único texto separado por comas, por ejemplo: "Rojo,Verde,Azul".
 */
public class ComponenteLista extends ComponenteVisual {

    private String items;

    public ComponenteLista(String nombre, int x, int y, int ancho, int alto, String items) {
        super(nombre, x, y, ancho, alto);
        this.items = (items == null || items.trim().isEmpty()) ? "Elemento1,Elemento2,Elemento3" : items;
    }

    private String[] obtenerArregloItems() {
        String[] partes = items.split(",");
        for (int i = 0; i < partes.length; i++) {
            partes[i] = partes[i].trim();
        }
        return partes;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.LISTA;
    }

    @Override
    public JComponent crearSwing() {
        JList<String> lista = new JList<>(obtenerArregloItems());
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBounds(x, y, ancho, alto);
        return scroll;
    }

    @Override
    public String getExtra() {
        return items;
    }

    @Override
    public void setExtra(String extra) {
        this.items = (extra == null || extra.trim().isEmpty()) ? "Elemento1" : extra;
    }

    @Override
    public String generarCodigoJava(String nombreVariable) {
        String[] partes = obtenerArregloItems();
        StringBuilder arreglo = new StringBuilder();
        for (int i = 0; i < partes.length; i++) {
            arreglo.append("\"").append(partes[i]).append("\"");
            if (i < partes.length - 1) {
                arreglo.append(", ");
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("String[] items").append(nombreVariable).append(" = {").append(arreglo).append("};\n");
        sb.append("JList<String> ").append(nombreVariable).append(" = new JList<>(items")
                .append(nombreVariable).append(");\n");
        sb.append("JScrollPane scroll").append(nombreVariable).append(" = new JScrollPane(")
                .append(nombreVariable).append(");\n");
        sb.append("scroll").append(nombreVariable).append(".setBounds(").append(x).append(", ").append(y)
                .append(", ").append(ancho).append(", ").append(alto).append(");\n");
        sb.append("panel.add(scroll").append(nombreVariable).append(");\n");
        return sb.toString();
    }
}
