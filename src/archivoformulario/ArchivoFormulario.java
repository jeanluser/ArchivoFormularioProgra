import java.io.*;


/**
 todo lo relacionado con ficheros: guardar y cargar
  el formulario diseñado, además de exportar el código generado o el
 reporte a un archivo de texto.
 
 Formato del fichero .form:
 Primera linea:  FORM|nombre|ancho|alto
 Siguientes:     TIPO|nombre|x|y|ancho|alto|asociadoA|extra
 */
public class ArchivoFormulario {

    private String nombreArchivo;

    public ArchivoFormulario(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public void guardar(Formulario formulario) {
        try {
            FileWriter escritor = new FileWriter(nombreArchivo, false);
            escritor.write("FORM|" + formulario.getNombre() + "|" + formulario.getAncho()
                    + "|" + formulario.getAlto() + "\n");
            for (ComponenteVisual componente : formulario.getComponentes()) {
                escritor.write(componente.getLinea() + "\n");
            }
            escritor.close();
        } catch (IOException e) {
            System.out.println("Error al guardar el formulario: " + e.getMessage());
        }
    }

    public Formulario cargar() {
        Formulario formulario = null;
        try {
            BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));
            String linea;
            boolean primeraLinea = true;

            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] datos = linea.split("\\|");

                if (primeraLinea) {
                    String nombreForm = datos.length > 1 ? datos[1] : "FormularioCargado";
                    int anchoForm = datos.length > 2 ? Integer.parseInt(datos[2]) : 600;
                    int altoForm = datos.length > 3 ? Integer.parseInt(datos[3]) : 400;
                    formulario = new Formulario(nombreForm, anchoForm, altoForm);
                    primeraLinea = false;
                } else if (formulario != null) {
                    ComponenteVisual componente = crearComponenteDesdeLinea(datos);
                    if (componente != null) {
                        formulario.agregarComponente(componente);
                    }
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("Error al cargar el formulario: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("El archivo tiene un formato invalido.");
        }
        return formulario;
    }

    private ComponenteVisual crearComponenteDesdeLinea(String[] datos) {
        if (datos.length < 6) {
            return null;
        }
        String tipo = datos[0];
        String nombre = datos[1];
        int x = Integer.parseInt(datos[2]);
        int y = Integer.parseInt(datos[3]);
        int ancho = Integer.parseInt(datos[4]);
        int alto = Integer.parseInt(datos[5]);
        String asociado = datos.length > 6 ? datos[6] : "";
        String extra = datos.length > 7 ? datos[7].replace("~~", "\n") : "";

        ComponenteVisual componente;
        switch (tipo) {
            case "ETIQUETA":
                componente = new ComponenteEtiqueta(nombre, x, y, ancho, alto, extra);
                break;
            case "BOTON":
                componente = new ComponenteBoton(nombre, x, y, ancho, alto, extra);
                break;
            case "CAMPO_TEXTO":
                componente = new ComponenteCampoTexto(nombre, x, y, ancho, alto, extra);
                break;
            case "AREA_TEXTO":
                componente = new ComponenteAreaTexto(nombre, x, y, ancho, alto, extra);
                break;
            case "LISTA":
                componente = new ComponenteLista(nombre, x, y, ancho, alto, extra);
                break;
            case "COMBO":
                componente = new ComponenteCombo(nombre, x, y, ancho, alto, extra);
                break;
            case "TABLA":
                componente = new ComponenteTabla(nombre, x, y, ancho, alto, extra);
                break;
            default:
                componente = null;
        }

        if (componente != null) {
            componente.setAsociadoA(asociado);
        }
        return componente;
    }

    public void guardarTexto(String contenido, String nombreArchivoDestino) {
        try {
            FileWriter escritor = new FileWriter(nombreArchivoDestino, false);
            escritor.write(contenido);
            escritor.close();
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }
}
