import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Panel lateral con los botones de la "paleta" de componentes, similar a la
 * paleta de componentes del editor visual de NetBeans. Cada boton le pide
 * a la ventana principal que agregue un componente nuevo de ese tipo.
 */
public class PanelPaleta extends JPanel implements ActionListener {

    private VentanaPrincipal ventana;

    private JButton btnEtiqueta;
    private JButton btnBoton;
    private JButton btnCampoTexto;
    private JButton btnAreaTexto;
    private JButton btnLista;
    private JButton btnCombo;
    private JButton btnTabla;

    public PanelPaleta(VentanaPrincipal ventana) {
        this.ventana = ventana;

        setLayout(new GridLayout(0, 1, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Paleta de componentes"));

        btnEtiqueta = new JButton("Etiqueta (JLabel)");
        btnBoton = new JButton("Boton (JButton)");
        btnCampoTexto = new JButton("Campo de texto (JTextField)");
        btnAreaTexto = new JButton("Area de texto (JTextArea)");
        btnLista = new JButton("Lista (JList)");
        btnCombo = new JButton("Combo (JComboBox)");
        btnTabla = new JButton("Tabla (JTable)");

        JButton[] botones = {btnEtiqueta, btnBoton, btnCampoTexto, btnAreaTexto, btnLista, btnCombo, btnTabla};
        for (JButton boton : botones) {
            boton.addActionListener(this);
            add(boton);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (origen == btnEtiqueta) {
            ventana.agregarComponenteNuevo(TipoComponente.ETIQUETA);
        } else if (origen == btnBoton) {
            ventana.agregarComponenteNuevo(TipoComponente.BOTON);
        } else if (origen == btnCampoTexto) {
            ventana.agregarComponenteNuevo(TipoComponente.CAMPO_TEXTO);
        } else if (origen == btnAreaTexto) {
            ventana.agregarComponenteNuevo(TipoComponente.AREA_TEXTO);
        } else if (origen == btnLista) {
            ventana.agregarComponenteNuevo(TipoComponente.LISTA);
        } else if (origen == btnCombo) {
            ventana.agregarComponenteNuevo(TipoComponente.COMBO);
        } else if (origen == btnTabla) {
            ventana.agregarComponenteNuevo(TipoComponente.TABLA);
        }
    }
}
