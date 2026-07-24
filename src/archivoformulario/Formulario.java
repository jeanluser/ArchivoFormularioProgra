import java.util.ArrayList;

/**
 * Representa el formulario que el usuario está diseñando: tiene un nombre,
 * un tamaño de lienzo y una lista de componentes visuales (relación
 * "contiene una lista de objetos de otra clase").
 */
public class Formulario {

    private String nombre;
    private int ancho;
    private int alto;
    private ArrayList<ComponenteVisual> componentes;

    public Formulario(String nombre, int ancho, int alto) {
        this.nombre = nombre;
        this.ancho = ancho;
        this.alto = alto;
        this.componentes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public ArrayList<ComponenteVisual> getComponentes() {
        return componentes;
    }

    public void agregarComponente(ComponenteVisual componente) {
        componentes.add(componente);
    }

    public void eliminarComponente(ComponenteVisual componente) {
        componentes.remove(componente);
    }

    public boolean existeNombre(String nombreBuscado) {
        for (ComponenteVisual c : componentes) {
            if (c.getNombre().equalsIgnoreCase(nombreBuscado)) {
                return true;
            }
        }
        return false;
    }

    public ComponenteVisual buscarPorNombre(String nombreBuscado) {
        for (ComponenteVisual c : componentes) {
            if (c.getNombre().equalsIgnoreCase(nombreBuscado)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Genera un archivo .java completo (una ventana Swing) equivalente al
     * formulario diseñado por el usuario. Esto cumple con el requisito de
     * "generar algún resultado" a partir de la estructura creada.
     */
    public String generarCodigoJava() {
        StringBuilder sb = new StringBuilder();
        sb.append("import javax.swing.*;\n");
        sb.append("import javax.swing.table.DefaultTableModel;\n");
        sb.append("import java.awt.*;\n\n");
        sb.append("public class ").append(nombre).append(" extends JFrame {\n\n");
        sb.append("    public ").append(nombre).append("() {\n");
        sb.append("        setTitle(\"").append(nombre).append("\");\n");
        sb.append("        setSize(").append(ancho + 20).append(", ").append(alto + 50).append(");\n");
        sb.append("        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);\n");
        sb.append("        setLocationRelativeTo(null);\n");
        sb.append("        setLayout(null);\n\n");
        sb.append("        JPanel panel = new JPanel();\n");
        sb.append("        panel.setLayout(null);\n");
        sb.append("        panel.setBounds(0, 0, ").append(ancho).append(", ").append(alto).append(");\n\n");

        int i = 1;
        for (ComponenteVisual c : componentes) {
            String variable = "comp" + i;
            sb.append("        // Componente de diseno: ").append(c.getNombre())
                    .append(" (").append(c.getTipo()).append(")");
            if (c.getAsociadoA() != null && !c.getAsociadoA().isEmpty()) {
                sb.append(" -> asociado a: ").append(c.getAsociadoA());
            }
            sb.append("\n");

            String codigoComponente = c.generarCodigoJava(variable);
            for (String linea : codigoComponente.split("\n")) {
                if (!linea.trim().isEmpty()) {
                    sb.append("        ").append(linea).append("\n");
                }
            }
            sb.append("\n");
            i++;
        }

        sb.append("        add(panel);\n");
        sb.append("        setVisible(true);\n");
        sb.append("    }\n\n");
        sb.append("    public static void main(String[] args) {\n");
        sb.append("        new ").append(nombre).append("();\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    /**
     * Genera un reporte de texto sencillo con el resumen del formulario.
     */
    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE DEL FORMULARIO\n");
        sb.append("=======================\n");
        sb.append("Nombre del formulario: ").append(nombre).append("\n");
        sb.append("Tamano del lienzo: ").append(ancho).append(" x ").append(alto).append(" px\n");
        sb.append("Cantidad de componentes: ").append(componentes.size()).append("\n");
        sb.append("-----------------------------------------------------\n");

        for (ComponenteVisual c : componentes) {
            sb.append("- Tipo: ").append(c.getTipo());
            sb.append(" | Nombre: ").append(c.getNombre());
            sb.append(" | Posicion: (").append(c.getX()).append(", ").append(c.getY()).append(")");
            sb.append(" | Tamano: ").append(c.getAncho()).append(" x ").append(c.getAlto());
            if (c.getAsociadoA() != null && !c.getAsociadoA().isEmpty()) {
                sb.append(" | Asociado a: ").append(c.getAsociadoA());
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
