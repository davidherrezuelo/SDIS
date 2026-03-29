/*
*   TimePrinter.java Imprime la hora cada segundo.
*/
package minileccion11.ejemplo.timeprinter;

import java.util.concurrent.atomic.AtomicInteger;

public class TimePrinter implements Runnable {
	static AtomicInteger hilos = new AtomicInteger(0);
	int esteHilo;
	public TimePrinter() {
		esteHilo = hilos.get();
		hilos.addAndGet(1);
	}
    public void run() {
        while (true) {
            System.out.println(new java.util.Date() + " en el hilo " + esteHilo);
            try { Thread.sleep(1000); // milis
            } catch (InterruptedException x) { }
        }
    }
}
