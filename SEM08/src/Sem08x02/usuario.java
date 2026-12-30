package Sem08x02;
import java.util.LinkedList;
import java.util.Queue;
// 1. Creamos la clase que representa el tipo de dato compuesto
public class usuario {
    String nombre;
    double monto;
    public usuario(String nombre, double monto) {
        this.nombre = nombre;
        this.monto = monto;
    }
    // Sobrescribimos toString para que se imprima legible
    @Override
    public String toString() {
    	return "nombre=" + nombre + " monto=" + monto + " ";
    }   
	public static void main(String[] args) {
		Queue<usuario> xCola=new LinkedList<>();
		xCola.offer(new usuario("1.Juana", 150.5));
		xCola.offer(new usuario("2.Javier", 100.4));
		xCola.offer(new usuario("3.Maria", 120.0));
		System.out.println(xCola);
		xCola.poll();
		System.out.println(xCola);
		
	}
}