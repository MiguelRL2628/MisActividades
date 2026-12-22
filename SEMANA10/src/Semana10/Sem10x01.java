package Semana10;

public class Sem10x01 {
	public static int BusquedaLineal(int[] xVector, int origen) {
		for (int i=0; i<xVector.length;i++) {
			if(xVector[i]==origen)
				return i;
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] xA= {8,-5,8,8,3,7,4,1,9};
		int x;
		x=BusquedaLineal(xA, 8);
		if (x!=-1)
			System.out.println("Encontrado en xA["+x+"]");
		else
			System.out.println("No encontrado");
	}

}
