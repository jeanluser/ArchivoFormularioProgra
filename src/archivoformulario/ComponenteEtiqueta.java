import javax.swing.JComponent;
import javax.swing.JLabel;

/**
 * Componente visual de tipo etiqueta (JLabel).
 */
public class ComponenteEtiqueta extends ComponenteVisual {

    private String texto;

    public ComponenteEtiqueta(String nombre, int x, int y, int ancho, int alto, String texto) {
        super(nombre, x, y, ancho, alto);
        this.texto = texto == null ? "Etiqueta" : texto;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.ETIQUETA;
    }

    @Override
    public JComponent crearSwing() {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setBounds(x, y, ancho, alto);
        return etiqueta;
    }

    @Override
    public String getExtra() {
        return texto;
    }

    @Override
    public void setExtra(String extra) {
        this.texto = extra;
    }

    @Override
    public String generarCodigoJava(String nombreVariable) {
        StringBuilder sb = new StringBuilder();
        sb.append("JLabel ").append(nombreVariable).append(" = new JLabel(\"").append(texto).append("\");\n");
        sb.append(nombreVariable).append(".setBounds(").append(x).append(", ").append(y).append(", ")
                .append(ancho).append(", ").append(alto).append(");\n");
        sb.append("panel.add(").append(nombreVariable).append(");\n");
        return sb.toString();
    }
}