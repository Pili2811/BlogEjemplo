package logica;

import java.time.LocalDateTime;

public class Comentario {
	// Atributos
	private LocalDateTime fechaCreacion;
	private String email;
	private String ip;
	private String texto;
	
	// Constructor
	public Comentario(String email, String ip, String texto) {
		this.email = email;
		this.ip = ip;
		this.texto = texto;
		this.fechaCreacion = LocalDateTime.now();
	}
	
	// Getters
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}
	public String getEmail() {
		return email;
	}
	public String getIp() {
		return ip;
	}
	public String getTexto() {
		return texto;
	}
	
	//toString
	@Override
    public String toString() {
        return "Comentario{" +
                "fechaCreacion=" + fechaCreacion +
                ", email='" + email + '\'' +
                ", ip='" + ip + '\'' +
                ", texto='" + texto + '\'' +
                '}';
	}
}
