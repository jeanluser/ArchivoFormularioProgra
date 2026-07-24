import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Panel que actua como "lienzo" de diseño (equivalente al lienzo del editor
 * visual de NetBeans). Aqui se dibujan los componentes reales de Swing en
 * las posiciones definidas por el modelo (ComponenteVisual), y se permite
 * arrastrarlos con el mouse para reubicarlos.
 */
public class PanelDiseno extends JPanel {

    private VentanaPrincipal ventana;
    private JComponent componenteSeleccionadoVisual;
    private Point puntoArrastreAnterior;

    public PanelDiseno(VentanaPrincipal ventana) {
        this.ventana = ventana;
        setLayout(null);
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
        setPreferredSize(new java.awt.Dimension(900, 700));
    }

    public void agregarComponenteVisual(ComponenteVisual modelo) {
        JComponent componenteSwing = modelo.crearSwing();
        componenteSwing.putClientProperty("modelo", modelo);
        registrarEventosArrastre(componenteSwing);
        add(componenteSwing);
        revalidate();
        repaint();
    }

    /**
     * Vuelve a construir todo el lienzo a partir del formulario actual.
     * Se usa despues de cargar un archivo, actualizar propiedades o eliminar
     * un componente.
     */
    public void reconstruirVista(Formulario formulario) {
        removeAll();
        for (ComponenteVisual modelo : formulario.getComponentes()) {
            JComponent componenteSwing = modelo.crearSwing();
            componenteSwing.putClientProperty("modelo", modelo);
            registrarEventosArrastre(componenteSwing);
            add(componenteSwing);
        }
        revalidate();
        repaint();
    }

    /**
     * Registra el mismo listener de arrastre en el componente raiz y en
     * todos sus componentes hijos (por ejemplo, la JTable dentro de un
     * JScrollPane), para que el arrastre funcione sin importar en que parte
     * del componente se haga clic.
     */
    private void registrarEventosArrastre(final JComponent raiz) {
        MouseAdapter adaptador = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                componenteSeleccionadoVisual = raiz;
                puntoArrastreAnterior = SwingUtilities.convertPoint(
                        (Component) e.getSource(), e.getPoint(), PanelDiseno.this);

                Object modelo = raiz.getClientProperty("modelo");
                if (modelo instanceof ComponenteVisual) {
                    ventana.seleccionarComponente((ComponenteVisual) modelo);
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (componenteSeleccionadoVisual != raiz) {
                    return;
                }
                Point puntoActual = SwingUtilities.convertPoint(
                        (Component) e.getSource(), e.getPoint(), PanelDiseno.this);

                int nuevoX = raiz.getX() + (puntoActual.x - puntoArrastreAnterior.x);
                int nuevoY = raiz.getY() + (puntoActual.y - puntoArrastreAnterior.y);
                if (nuevoX < 0) {
                    nuevoX = 0;
                }
                if (nuevoY < 0) {
                    nuevoY = 0;
                }

                raiz.setLocation(nuevoX, nuevoY);
                puntoArrastreAnterior = puntoActual;

                Object modelo = raiz.getClientProperty("modelo");
                if (modelo instanceof ComponenteVisual) {
                    ComponenteVisual componenteVisual = (ComponenteVisual) modelo;
                    componenteVisual.setX(nuevoX);
                    componenteVisual.setY(nuevoY);
                    ventana.actualizarCamposPosicion(nuevoX, nuevoY);
                }
            }
        };
        registrarRecursivo(raiz, adaptador);
    }

    private void registrarRecursivo(Component componente, MouseAdapter adaptador) {
        componente.addMouseListener(adaptador);
        componente.addMouseMotionListener(adaptador);
        if (componente instanceof Container) {
            for (Component hijo : ((Container) componente).getComponents()) {
                registrarRecursivo(hijo, adaptador);
            }
        }
    }
}
