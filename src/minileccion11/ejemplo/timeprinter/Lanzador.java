package minileccion11.ejemplo.timeprinter;

public class Lanzador{
    public static void main(String[ ] args) {
        final Runnable tarea = new TimePrinter();
        final Runnable tarea2 = new TimePrinter();
        new Thread(tarea, "Hilo de TimePrinter").start();
        new Thread(tarea2, "Hilo de TimePrinter2").start();
        // resto del programa
    }
}