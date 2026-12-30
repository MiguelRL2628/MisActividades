package Sem08x02;
import java.util.LinkedList;
import java.util.Queue;

public class Estudiante {
    String nombre;
    double nota;
    public Estudiante(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }
  
    @Override
    public String toString() {
    	return "nombre=" + nombre + " nota=" + nota + " ";
    }   
	public static void main(String[] args) {
		Queue<Estudiante> xCola=new LinkedList<>();
		xCola.offer(new Estudiante("1.Juan", 20.0));
		xCola.offer(new Estudiante("2.Miguel", 10.4));
		xCola.offer(new Estudiante("3.Maria", 12.0));
		xCola.offer(new Estudiante("4.Marcial", 20.0));
		xCola.offer(new Estudiante("5.Adrian", 10.8));
		xCola.offer(new Estudiante("6.Pedro", 12.0));
		System.out.println(xCola);
		xCola.poll();
		System.out.println(xCola);
		
	}
}
