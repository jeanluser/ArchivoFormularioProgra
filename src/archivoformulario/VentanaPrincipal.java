import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;

/**
 * Ventana principal del mini diseñador de formularios. Contiene:
 *  - Un menu de Archivo (nuevo, guardar, abrir, generar codigo, generar reporte).
 *  - La paleta de componentes (PanelPaleta) a la izquierda.
 *  - El lienzo de diseño (PanelDiseno) al centro.
 *  - El panel de propiedades a la derecha, para editar el componente seleccionado.
 *  - El panel de "Codigo generado", que se mantiene sincronizado con el
 *    estado real del formulario (se redibuja completo en cada cambio).
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private GestorFormulario gestor;
    private JLabel lblEstado;
    private PanelPaleta panelPaleta;
    private PanelDiseno panelDiseno;

    private JLabel lblTipoActual;
    private JTextField txtNombreComp;
    private JTextField txtX, txtY, txtAncho, txtAlto, txtExtra, txtAsociado;
    private JButton btnActualizar, btnEliminar;

    private JMenuItem itemNuevo, itemGuardar, itemAbrir, itemGenerarCodigo, itemGenerarReporte, itemSalir;

    private ComponenteVisual componenteSeleccionado;
    private int contadorNombres = 1;

    private JTextArea areaCodigo;

    public VentanaPrincipal() {
        gestor = new GestorFormulario();

        setTitle("Mini Disenador de Formularios - Proyecto Final Programacion 2");
        setSize(1050, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        crearMenu();

        panelPaleta = new PanelPaleta(this);
        panelDiseno = new PanelDiseno(this);
        JScrollPane scrollDiseno = new JScrollPane(panelDiseno);

        JPanel panelPropiedades = crearPanelPropiedades();

        add(panelPaleta, BorderLayout.WEST);
        add(scrollDiseno, BorderLayout.CENTER);
        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.add(panelPropiedades, BorderLayout.NORTH);
        panelDerecho.add(crearPanelCodigo(), BorderLayout.CENTER);
        add(panelDerecho, BorderLayout.EAST);

        lblEstado = new JLabel("Listo.");
        lblEstado.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        add(lblEstado, BorderLayout.SOUTH);

        // Deja el panel de codigo mostrando el esqueleto del formulario
        // vacio desde el arranque.
        actualizarAreaCodigo();

        setVisible(true);
    }

    private JPanel crearPanelCodigo() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Codigo generado"));

        areaCodigo = new JTextArea();
        areaCodigo.setEditable(false);
        areaCodigo.setFont(new Font("Monospaced", Font.PLAIN, 12));

        panel.add(new JScrollPane(areaCodigo), BorderLayout.CENTER);
        return panel;
    }

    /**
     * Redibuja TODO el contenido del panel "Codigo generado" a partir del
     * estado actual del formulario (gestor.generarCodigoJava()).
     * Se llama despues de cualquier cambio estructural: agregar, editar,
     * eliminar, abrir o crear un formulario nuevo. Asi el panel nunca queda
     * desincronizado ni con "codigo fantasma" de componentes ya eliminados.
     */
    private void actualizarAreaCodigo() {
        areaCodigo.setText(gestor.generarCodigoJava());
    }

    private void crearMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");

        itemNuevo = new JMenuItem("Nuevo formulario");
        itemGuardar = new JMenuItem("Guardar formulario...");
        itemAbrir = new JMenuItem("Abrir formulario...");
        itemGenerarCodigo = new JMenuItem("Generar codigo Java");
        itemGenerarReporte = new JMenuItem("Generar reporte");
        itemSalir = new JMenuItem("Salir");

        itemNuevo.addActionListener(this);
        itemGuardar.addActionListener(this);
        itemAbrir.addActionListener(this);
        itemGenerarCodigo.addActionListener(this);
        itemGenerarReporte.addActionListener(this);
        itemSalir.addActionListener(this);

        menuArchivo.add(itemNuevo);
        menuArchivo.add(itemGuardar);
        menuArchivo.add(itemAbrir);
        menuArchivo.addSeparator();
        menuArchivo.add(itemGenerarCodigo);
        menuArchivo.add(itemGenerarReporte);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        menuBar.add(menuArchivo);
        setJMenuBar(menuBar);
    }

    private JPanel crearPanelPropiedades() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 3, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Propiedades del componente"));
        panel.setPreferredSize(new Dimension(230, 400));

        lblTipoActual = new JLabel("Ningun componente seleccionado");
        panel.add(lblTipoActual);

        panel.add(new JLabel("Nombre:"));
        txtNombreComp = new JTextField();
        panel.add(txtNombreComp);

        panel.add(new JLabel("Posicion X:"));
        txtX = new JTextField();
        panel.add(txtX);

        panel.add(new JLabel("Posicion Y:"));
        txtY = new JTextField();
        panel.add(txtY);

        panel.add(new JLabel("Ancho:"));
        txtAncho = new JTextField();
        panel.add(txtAncho);

        panel.add(new JLabel("Alto:"));
        txtAlto = new JTextField();
        panel.add(txtAlto);

        panel.add(new JLabel("Texto / items / columnas:"));
        txtExtra = new JTextField();
        panel.add(txtExtra);

        panel.add(new JLabel("Asociado a (nombre de otro comp.):"));
        txtAsociado = new JTextField();
        panel.add(txtAsociado);

        btnActualizar = new JButton("Actualizar componente");
        btnEliminar = new JButton("Eliminar componente");
        btnActualizar.addActionListener(this);
        btnEliminar.addActionListener(this);
        panel.add(btnActualizar);
        panel.add(btnEliminar);

        return panel;
    }

    /**
     * Llamado por PanelPaleta cuando el usuario hace clic en un boton de la paleta.
     */
    public void agregarComponenteNuevo(TipoComponente tipo) {
        String nombre = "comp" + contadorNombres;
        contadorNombres++;

        int x = 20;
        int y = 20;
        ComponenteVisual nuevo;

        switch (tipo) {
            case ETIQUETA:
                nuevo = new ComponenteEtiqueta(nombre, x, y, 110, 25, "Etiqueta");
                break;
            case BOTON:
                nuevo = new ComponenteBoton(nombre, x, y, 110, 30, "Boton");
                break;
            case CAMPO_TEXTO:
                nuevo = new ComponenteCampoTexto(nombre, x, y, 140, 28, "");
                break;
            case AREA_TEXTO:
                nuevo = new ComponenteAreaTexto(nombre, x, y, 160, 90, "");
                break;
            case LISTA:
                nuevo = new ComponenteLista(nombre, x, y, 130, 90, "Elemento1,Elemento2,Elemento3");
                break;
            case COMBO:
                nuevo = new ComponenteCombo(nombre, x, y, 130, 28, "Opcion1,Opcion2,Opcion3");
                break;
            case TABLA:
                nuevo = new ComponenteTabla(nombre, x, y, 220, 110, "Columna1,Columna2");
                break;
            default:
                return;
        }

        String error = gestor.agregarComponente(nuevo);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }
        panelDiseno.agregarComponenteVisual(nuevo);

        actualizarAreaCodigo();
    }

    /**
     * Llamado por PanelDiseno cuando el usuario hace clic sobre un componente del lienzo.
     */
    public void seleccionarComponente(ComponenteVisual componente) {
        this.componenteSeleccionado = componente;
        lblTipoActual.setText("Seleccionado: " + componente.getTipo());
        txtNombreComp.setText(componente.getNombre());
        txtX.setText(String.valueOf(componente.getX()));
        txtY.setText(String.valueOf(componente.getY()));
        txtAncho.setText(String.valueOf(componente.getAncho()));
        txtAlto.setText(String.valueOf(componente.getAlto()));
        txtExtra.setText(componente.getExtra());
        txtAsociado.setText(componente.getAsociadoA());
    }

    /**
     * Llamado por PanelDiseno mientras se arrastra un componente, para mantener
     * sincronizados los campos de posicion en el panel de propiedades.
     */
    public void actualizarCamposPosicion(int x, int y) {
        txtX.setText(String.valueOf(x));
        txtY.setText(String.valueOf(y));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (origen == itemNuevo) {
            manejarNuevoFormulario();
        } else if (origen == itemGuardar) {
            manejarGuardarFormulario();
        } else if (origen == itemAbrir) {
            manejarAbrirFormulario();
        } else if (origen == itemGenerarCodigo) {
            generarConHilo(true);
        } else if (origen == itemGenerarReporte) {
            generarConHilo(false);
        } else if (origen == itemSalir) {
            System.exit(0);
        } else if (origen == btnActualizar) {
            actualizarComponenteSeleccionado();
        } else if (origen == btnEliminar) {
            eliminarComponenteSeleccionado();
        }
    }

    private void manejarNuevoFormulario() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del nuevo formulario:", "Formulario1");
        if (nombre != null && !nombre.trim().isEmpty()) {
            gestor.nuevoFormulario(nombre.trim(), 700, 450);
            panelDiseno.reconstruirVista(gestor.getFormulario());
            limpiarSeleccion();
            actualizarAreaCodigo();
        }
    }

    private void manejarGuardarFormulario() {
        String sugerido = gestor.getFormulario().getNombre() + ".form";
        String nombreArchivo = JOptionPane.showInputDialog(this, "Nombre del archivo (.form):", sugerido);
        if (nombreArchivo != null && !nombreArchivo.trim().isEmpty()) {
            gestor.guardarFormulario(nombreArchivo.trim());
            JOptionPane.showMessageDialog(this, "Formulario guardado en: " + nombreArchivo.trim());
        }
    }

    private void manejarAbrirFormulario() {
        String nombreArchivo = JOptionPane.showInputDialog(this, "Nombre del archivo a abrir (.form):");
        if (nombreArchivo != null && !nombreArchivo.trim().isEmpty()) {
            String error = gestor.cargarFormulario(nombreArchivo.trim());
            if (error != null) {
                JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                panelDiseno.reconstruirVista(gestor.getFormulario());
                limpiarSeleccion();
                actualizarAreaCodigo();
            }
        }
    }

    private void actualizarComponenteSeleccionado() {
        if (componenteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Primero selecciona un componente del lienzo.");
            return;
        }
        try {
            String nombreNuevo = txtNombreComp.getText().trim();
            int x = Integer.parseInt(txtX.getText().trim());
            int y = Integer.parseInt(txtY.getText().trim());
            int ancho = Integer.parseInt(txtAncho.getText().trim());
            int alto = Integer.parseInt(txtAlto.getText().trim());
            String extra = txtExtra.getText();
            String asociado = txtAsociado.getText().trim();

            if (nombreNuevo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacio.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!nombreNuevo.equalsIgnoreCase(componenteSeleccionado.getNombre())
                    && gestor.getFormulario().existeNombre(nombreNuevo)) {
                JOptionPane.showMessageDialog(this, "Ya existe otro componente con ese nombre.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (ancho <= 0 || alto <= 0) {
                JOptionPane.showMessageDialog(this, "El ancho y el alto deben ser mayores a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (x < 0 || y < 0) {
                JOptionPane.showMessageDialog(this, "La posicion no puede ser negativa.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String errorAsociacion = gestor.actualizarAsociacion(componenteSeleccionado, asociado);
            if (errorAsociacion != null) {
                JOptionPane.showMessageDialog(this, errorAsociacion, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            componenteSeleccionado.setNombre(nombreNuevo);
            componenteSeleccionado.setX(x);
            componenteSeleccionado.setY(y);
            componenteSeleccionado.setAncho(ancho);
            componenteSeleccionado.setAlto(alto);
            componenteSeleccionado.setExtra(extra);

            panelDiseno.reconstruirVista(gestor.getFormulario());
            actualizarAreaCodigo();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Posicion X, Y, ancho y alto deben ser numeros enteros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarComponenteSeleccionado() {
        if (componenteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Primero selecciona un componente del lienzo.");
            return;
        }
        gestor.eliminarComponente(componenteSeleccionado);
        panelDiseno.reconstruirVista(gestor.getFormulario());
        limpiarSeleccion();
        actualizarAreaCodigo();
    }

    private void generarConHilo(final boolean esCodigo) {
        itemGenerarCodigo.setEnabled(false);
        itemGenerarReporte.setEnabled(false);

        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                String[] pasos = {
                        "Analizando componentes...",
                        "Ordenando estructura...",
                        esCodigo ? "Generando codigo Java..." : "Generando reporte..."
                };

                for (final String paso : pasos) {
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            lblEstado.setText(paso);
                        }
                    });
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException ex) {
                        System.out.println("Proceso interrumpido");
                    }
                }

                final String resultado = esCodigo ? gestor.generarCodigoJava() : gestor.generarReporte();

                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        lblEstado.setText("Listo.");
                        itemGenerarCodigo.setEnabled(true);
                        itemGenerarReporte.setEnabled(true);
                        new VentanaCodigoGenerado(resultado, gestor, esCodigo);
                    }
                });
            }
        });
        hilo.start();
    }

    private void limpiarSeleccion() {
        componenteSeleccionado = null;
        lblTipoActual.setText("Ningun componente seleccionado");
        txtNombreComp.setText("");
        txtX.setText("");
        txtY.setText("");
        txtAncho.setText("");
        txtAlto.setText("");
        txtExtra.setText("");
        txtAsociado.setText("");
    }
}