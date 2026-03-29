package minileccion12.tcp.server;

@FunctionalInterface
public interface Proceso {
	public String procesaLinea(String linea);
}

