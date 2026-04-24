package logica;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Blog {
    // Atributos
    private static int consecutivo = 0;
    private int codigo;
    private String nombre;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private Map<Integer, Publicacion> publicaciones;
    
    // Constructor
    public Blog(String nombre, String descripcion) {
        consecutivo++;
        this.codigo = consecutivo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaCreacion = LocalDateTime.now();
        this.publicaciones = new HashMap<>();
    }
    // Getters y Setters
    public int getCodigo() {
        return codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    // Métodos de Publicaciones
    public void crearPublicacion(String titulo, String texto, String nombreCreador) {
        Publicacion nueva = new Publicacion(titulo, texto, nombreCreador);
        publicaciones.put(nueva.getCodigo(), nueva);
    }
    public String getPublicacionString(int codigo) {
        Publicacion pub = publicaciones.get(codigo);
        if (pub != null) {
            return pub.toString();
        }
        return "Publicación con código " + codigo + " no encontrada.";
    }

    public Map<Integer, String> getTitulosPublicaciones() {
        Map<Integer, String> titulos = new HashMap<>();
        for (Map.Entry<Integer, Publicacion> entry : publicaciones.entrySet()) {
            titulos.put(entry.getKey(), entry.getValue().getTitulo());
        }
        return titulos;
    }

    // Metodos de Comentarios 
    public void agregarComentario(int codigoPublicacion, String email, String ip, String texto) {
        Publicacion pub = publicaciones.get(codigoPublicacion);
        if (pub != null) {
            pub.agregarComentario(email, ip, texto);
        } else {
            System.out.println("Publicación con código " + codigoPublicacion + " no encontrada.");
        }
    }
    public void borrarComentario(int codigoPublicacion, int posicion) {
        Publicacion pub = publicaciones.get(codigoPublicacion);
        if (pub != null) {
            pub.borrarComentario(posicion);
        } else {
            System.out.println("Publicación con código " + codigoPublicacion + " no encontrada.");
        }
    }
    @Override
    public String toString() {
        return "Blog{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", totalPublicaciones=" + publicaciones.size() +
                '}';
    }
}