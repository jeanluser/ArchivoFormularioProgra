import javax.swing.*;

/**
 * Componente visual de tipo área de texto (JTextArea dentro de un JScrollPane).
 */
public class ComponenteAreaTexto extends ComponenteVisual {

    private String textoDefecto;

    public ComponenteAreaTexto(String nombre, int x, int y, int ancho, int alto, String textoDefecto) {
        super(nombre, x, y, ancho, alto);
        this.textoDefecto = textoDefecto == null ? "" : textoDefecto;
    }

    
    public TipoComponente getTipo() {
        return TipoComponente.AREA_TEXTO;
    }

    
    public JComponent crearSwing() {
        JTextArea area = new JTextArea(textoDefecto);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(x, y, ancho, alto);
        return scroll;
    }

    
    public String getExtra() {
        return textoDefecto;
    }

    
    public void setExtra(String extra) {
        this.textoDefecto = extra;
    }


    public String generarCodigoJava(String nombreVariable) {
        StringBuilder sb = new StringBuilder();
        sb.append("JTextArea ").append(nombreVariable).append(" = new JTextArea(\"")
                .append(textoDefecto.replace("\n", "\\n")).append("\");\n");
        sb.append("JScrollPane scroll").append(nombreVariable).append(" = new JScrollPane(")
                .append(nombreVariable).append(");\n");
        sb.append("scroll").append(nombreVariable).append(".setBounds(").append(x).append(", ").append(y)
                .append(", ").append(ancho).append(", ").append(alto).append(");\n");
        sb.append("panel.add(scroll").append(nombreVariable).append(");\n");
        return sb.toString();
    }
}
