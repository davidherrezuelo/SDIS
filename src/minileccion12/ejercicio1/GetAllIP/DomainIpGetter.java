package minileccion12.ejercicio1.GetAllIP;

import java.net.*;
import java.util.Scanner;

public class DomainIpGetter {
	static InetAddress[] todasLasIPs;
	
	public static void main(String[] args) {
		String dominio;
		Scanner sc = new Scanner(System.in);
		System.out.print("introduce el dominio a examinar: ");
		while(!(dominio = sc.nextLine()).isEmpty()) {
			
			try {
				todasLasIPs = InetAddress.getAllByName(dominio);
			} catch (UnknownHostException e) {
				e.printStackTrace();
			}
			
			for (InetAddress ip : todasLasIPs){
				System.out.println(ip.getHostAddress());
			}
			System.out.print("introduce el dominio a examinar: ");
		}
		sc.close();
		
		return;
	}
}
