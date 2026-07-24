/**
 * Clase gestora (controladora) del diseñador. Es la que aplica las
 * validaciones básicas antes de modificar el formulario, y coordina el uso
 * de la clase de ficheros (ArchivoFormulario) para guardar/cargar.
 */
public class GestorFormulario {

    private Formulario formulario;
    private ArchivoFormulario archivo;

    public GestorFormulario() {
        this.formulario = new Formulario("MiFormulario", 700, 450);
    }

    public Formulario getFormulario() {
        return formulario;
    }

    public void nuevoFormulario(String nombre, int ancho, int alto) {
        this.formulario = new Formulario(nombre, ancho, alto);
    }

    /**
     * Intenta agregar un componente al formulario actual, aplicando
     * validaciones básicas. Devuelve null si todo esta correcto, o un
     * mensaje de error si no se pudo agregar.
     */
    public String agregarComponente(ComponenteVisual componente) {
        if (componente == null) {
            return "No se pudo crear el componente.";
        }
        if (componente.getNombre() == null || componente.getNombre().trim().isEmpty()) {
            return "El nombre del componente no puede estar vacio.";
        }
        if (formulario.existeNombre(componente.getNombre())) {
            return "Ya existe un componente con el nombre '" + componente.getNombre() + "'.";
        }
        if (componente.getAncho() <= 0 || componente.getAlto() <= 0) {
            return "El ancho y el alto deben ser mayores a 0.";
        }
        if (componente.getX() < 0 || componente.getY() < 0) {
            return "La posicion (x, y) no puede ser negativa.";
        }
        formulario.agregarComponente(componente);
        return null;
    }

    /**
     * Valida y actualiza la asociacion/relacion entre dos componentes.
     */
    public String actualizarAsociacion(ComponenteVisual componente, String nombreAsociado) {
        if (nombreAsociado != null && !nombreAsociado.trim().isEmpty()) {
            if (nombreAsociado.trim().equalsIgnoreCase(componente.getNombre())) {
                return "Un componente no puede asociarse a si mismo.";
            }
            if (formulario.buscarPorNombre(nombreAsociado.trim()) == null) {
                return "No existe ningun componente con el nombre '" + nombreAsociado.trim() + "'.";
            }
        }
        componente.setAsociadoA(nombreAsociado == null ? "" : nombreAsociado.trim());
        return null;
    }

    public void eliminarComponente(ComponenteVisual componente) {
        formulario.eliminarComponente(componente);
    }

    public void guardarFormulario(String nombreArchivo) {
        archivo = new ArchivoFormulario(nombreArchivo);
        archivo.guardar(formulario);
    }

    public String cargarFormulario(String nombreArchivo) {
        archivo = new ArchivoFormulario(nombreArchivo);
        Formulario cargado = archivo.cargar();
        if (cargado == null) {
            return "No se pudo cargar el archivo '" + nombreArchivo + "'. Verifica el nombre y que exista.";
        }
        this.formulario = cargado;
        return null;
    }

    public String generarCodigoJava() {
        return formulario.generarCodigoJava();
    }

    public String generarReporte() {
        return formulario.generarReporte();
    }
}
