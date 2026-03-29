package minileccion12.ejercicio2.IPAddrTest;

import java.net.*;

public class IPAddrTest {
	
	public static void main(final String[ ] args) throws UnknownHostException {
		InetAddress ip=InetAddress.getByName("localhost");
		System.out.println("IpAddress: " + ip.toString());
		String name = ip.getHostName(); 
		System.out.println("Host Nombre: " + name);
		name = ip.getCanonicalHostName(); 
		System.out.println("Host Nombre completo: " + name);
	}
}
