import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Ventana secundaria que muestra el resultado generado (codigo Java o
 * reporte de texto) y permite guardarlo en un archivo, cumpliendo con el
 * requisito de "generar algun resultado a partir de la estructura creada".
 */
public class VentanaCodigoGenerado extends JFrame implements ActionListener {

    private JTextArea areaTexto;
    private JButton btnGuardar;
    private GestorFormulario gestor;
    private boolean esCodigo;

    public VentanaCodigoGenerado(String contenido, GestorFormulario gestor, boolean esCodigo) {
        this.gestor = gestor;
        this.esCodigo = esCodigo;

        setTitle(esCodigo ? "Codigo Java generado" : "Reporte del formulario");
        setSize(650, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        areaTexto = new JTextArea(contenido);
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 13));
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        btnGuardar = new JButton(esCodigo ? "Guardar como .java" : "Guardar como .txt");
        btnGuardar.addActionListener(this);
        add(btnGuardar, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String sugerido = esCodigo
                ? gestor.getFormulario().getNombre() + ".java"
                : gestor.getFormulario().getNombre() + "_reporte.txt";

        String nombreArchivo = JOptionPane.showInputDialog(this, "Nombre del archivo:", sugerido);
        if (nombreArchivo == null || nombreArchivo.trim().isEmpty()) {
            return;
        }
        try {
            FileWriter escritor = new FileWriter(nombreArchivo.trim(), false);
            escritor.write(areaTexto.getText());
            escritor.close();
            JOptionPane.showMessageDialog(this, "Archivo guardado: " + nombreArchivo.trim());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
