package arrays;

public class Ejercicios3 {
	
	//1.Tome un array de floats y devuelva la suma de todos sus elementos.

	public static float sumaArray(float[] array) {
		float suma = 0;
		for(int i=0; i<array.length; i++)
			suma+=array[i];
		return suma;
	}
	
	//2. Busque un valor específico en un array de ints (no ordenado) y devuelva su posición, o-1 si el valor no existe.
	
	public int encuentraPosicion (int[]array, int valor) {
		int pos = -1;
		for(int i=0; i<array.length;i++) {
			if(array[i]==valor)
				pos = i;	
		}
		return pos;
	}
	
	
	
	public static void main(String[] args) {
		
		float[] array = {1,2,3,4,5};
		for(int i=0; i<array.length; i++)
			System.out.println(array[i]);
		System.out.println("La suma de todos los elementos es igual a: " + sumaArray(array));
		
	System.out.println("--------------------------------------------------");
		Ejercicios3 ej = new Ejercicios3();
		int[] arrayInt = {1,2,3,4,5};
		System.out.println("El número 4 del array se encuentra en la posición: " + ej.encuentraPosicion(arrayInt,4));
		
	System.out.println("--------------------------------------------------");
		
		
	
		
		
		
		
		
		
		
		
	}

}
