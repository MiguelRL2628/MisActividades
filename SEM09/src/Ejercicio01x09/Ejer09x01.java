package Ejercicio01x09;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;
public class Ejer09x01 {
	public static void main(String[] args) {
		Map<String, Integer> edades = new HashMap<>();
		//Insertar elementos (clave; valor)
		edades.put("Juana", 17);
		edades.put("Carlos", 18);
		edades.put("Inez", 20);
		System.out.println("Edad de Ana:" + edades.get("Juana"));
		//Modificar un valor (clave duplicada reemplaza el valor previo)
		edades.put("Juana", 20);
		//Obtener un valor por clave
		System.out.println("Edad de Ana:" + edades.get("Juana"));
		
	}

}
