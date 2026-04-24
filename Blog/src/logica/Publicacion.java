package logica;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Publicacion {
    // Atributos
    private static int consecutivo = 0;
    private int codigo;
    private String titulo;
    private String texto;
    private String nombreCreador;
    private LocalDateTime fechaPublicacion;
    private List<Comentario> comentarios;
    // Constructor
    public Publicacion(String titulo, String texto, String nombreCreador) {
        consecutivo++;
        this.codigo = consecutivo;
        this.titulo = titulo;
        this.texto = texto;
        this.nombreCreador = nombreCreador;
        this.fechaPublicacion = LocalDateTime.now();
        this.comentarios = new ArrayList<>();
    }
    // Getters
    public int getCodigo() {
        return codigo;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getTexto() {
        return texto;
    }
    public String getNombreCreador() {
        return nombreCreador;
    }
    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }
    // Agregar comentario
    public void agregarComentario(String email, String ip, String texto) {
        Comentario c = new Comentario(email, ip, texto);
        comentarios.add(c);
    }
    // Borrar comentario
    public void borrarComentario(int posicion) {
        if (posicion >= 0 && posicion < comentarios.size()) {
            comentarios.remove(posicion);
        } else {
            System.out.println("Posición inválida: " + posicion);
        }
    }
    // toString
    public String toString() {
        String resultado = titulo + "\n";
        resultado += "Creador: " + nombreCreador + " - ";
        resultado += fechaPublicacion.toString() + "\n";
        resultado += texto + "\n";
        resultado += "Comentarios: ";
        if (comentarios.isEmpty()) {
            resultado += "Sin comentarios.";
        } else {
            for (Comentario c : comentarios) {
                resultado += c.toString() + "\n\n";
            }
        }
        return resultado;
    }
}