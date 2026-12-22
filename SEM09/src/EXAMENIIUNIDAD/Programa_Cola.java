package EXAMENIIUNIDAD;
import java.util.Scanner;
import java.util.ArrayList;
public class Programa_Cola {
		
	public static void menu() {
		System.out.println("ATENCION EN EL COMEDOR");
		System.out.println("==== == ======== =====");
		System.out.println("1. Registrar comensal");
		System.out.println("2. Atender comensal");		
		System.out.println("3. Salir");		
		System.out.print("Elija opcion <1-3>: ");		
	}
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		ArrayList<Integer> xCola=new ArrayList<>();
		int opc,xelem;
		do {
			menu();
			opc=teclado.nextInt();
			switch(opc) {
			case 1:
				System.out.println("Ingrese codigo: ");
				xelem=teclado.nextInt();
				xCola.add(xelem);
				System.out.println(xCola);
				break;
			case 2:
				if (!xCola.isEmpty()) {
					System.out.println("Atendiendo a: " + xCola);
					System.out.println("Sirviendo...... ");
				    System.out.println("Entrada: Sopa de verduras. ");
				    System.out.println("Segundo: Carapulcra con sopa seca. ");
				    System.out.println("Postre: Gelatina. ");
				    System.out.println("Bebida: Chicha morada. ");
				}else {
					System.out.println("Sin estudiantes en la cola");
				System.out.println(xCola);
				}
				break;
			case 3:
				System.out.println("Estudiantes atendidos: " + xCola);
				break;
			case 4:
				System.out.println("Saliendo....");
			default:
				System.out.println("Opción no permitida ");
			}
		}while (opc!=3);
	}
}