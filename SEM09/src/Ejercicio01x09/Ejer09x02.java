package Ejercicio01x09;
import java.util.HashSet;
import java.util.Set;
public class Ejer09x02 {
	public static void main(String[] args) {    
        Set<Integer> numeros = new HashSet<>();
        
        numeros.add(1);
        numeros.add(23);
        numeros.add(35);
        numeros.add(36);
        numeros.add(1);
        numeros.add(45);
        numeros.add(45);
        numeros.add(1);
        
        System.out.println("¿Contiene el numero 25?: " + numeros.contains(25)); // true
        
        System.out.println("Numeros registrados: " + numeros);   
	}
}
