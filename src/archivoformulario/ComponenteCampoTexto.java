import javax.swing.JComponent;
import javax.swing.JTextField;

/**
 * Componente visual de tipo campo de texto (JTextField).
 */
public class ComponenteCampoTexto extends ComponenteVisual {

    private String textoDefecto;

    public ComponenteCampoTexto(String nombre, int x, int y, int ancho, int alto, String textoDefecto) {
        super(nombre, x, y, ancho, alto);
        this.textoDefecto = textoDefecto == null ? "" : textoDefecto;
    }

    @Override
    public TipoComponente getTipo() {
        return TipoComponente.CAMPO_TEXTO;
    }

    @Override
    public JComponent crearSwing() {
        JTextField campo = new JTextField(textoDefecto);
        campo.setBounds(x, y, ancho, alto);
        return campo;
    }

    @Override
    public String getExtra() {
        return textoDefecto;
    }

    @Override
    public void setExtra(String extra) {
        this.textoDefecto = extra;
    }

    @Override
    public String generarCodigoJava(String nombreVariable) {
        StringBuilder sb = new StringBuilder();
        sb.append("JTextField ").append(nombreVariable).append(" = new JTextField(\"").append(textoDefecto).append("\");\n");
        sb.append(nombreVariable).append(".setBounds(").append(x).append(", ").append(y).append(", ")
                .append(ancho).append(", ").append(alto).append(");\n");
        sb.append("panel.add(").append(nombreVariable).append(");\n");
        return sb.toString();
    }
}
