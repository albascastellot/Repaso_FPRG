package tiposDatos_sentenciasControl;

import java.util.ArrayList;

public class Ejercicios2 {

	/*4.  Calcule el mínimo y el máximo de una serie de números enteros positivos introducidos por
	 *  el usuario. Cuando el usuario introduzca un número negativo se considerará que el anterior
	 *  a este es el último número.
	 */
	public ArrayList<Integer> minMaxSerie (ArrayList<Integer> serie) {
		int min = 0;
		int max = 0;
		ArrayList<Integer> minMaxSerie = new ArrayList<>();
		for(int i=0; i<serie.size();i++) {
			if(i<min)
				min = i;
			if(i>max)
				max = i;
		}
		minMaxSerie.add(min);
		minMaxSerie.add(max);
		return minMaxSerie;
	}
	//5.
	public static boolean esPrimo(long num) {
		if(num==1)
			return false; 
		if(num==2)
			return true; 
		if(num%2 == 0)
			return false; //ningún número par es primo, excepto el 2
		for(long n=3; n*n<=num; n+=2) 
			if(num%n == 0)
				return false;
		return true;
	}
	
	
	
	public static void main(String[] args) {
		/*1.definir variables que representen nº dias de un año
		 * nº de horas de un día, nº de minutos que tiene una hora, nº de segundos 
		 * que tiene un minuto
		 * 
		 * variables que ocupen el mínimo espacio en memoria posible
		 * calcular nº de segundos que tiene un año y alamcenarlo en otra variable
		 */
		int diasAño = 365;
		int horasDia = 24;
		int minutosHora = 60;
		int segundosMinuto = 60;
		int segundosAño = diasAño*horasDia*minutosHora*segundosMinuto;
		
		/*2. mostrar por pantalla mayores numeros enteros que pueden representar
		 * mediante un char, un short y un int.
		 */
		System.out.println("EJ 2.-----------------------------------");
		
		char maxChar = Character.MAX_VALUE;
		short maxShort = Short.MAX_VALUE;
		int maxInt = Integer.MAX_VALUE;
		
		System.out.println("Máximo valor char posible: " + maxChar);
		System.out.println("Máximo valor short posible: " + maxShort);
		System.out.println("Máximo valor int posible: " + maxInt);
		
		/*3. Calcule la suma de todos los múltiplos de 5 comprendidos entre 1 y 100. También debe
		 * calcular cuántos hay y mostrar visualizar cada uno de ellos.
		 */
		System.out.println("EJ 3.--------------------------------");

		int suma = 0;
		int numeroMultiplos = 0;
		for(int i=1; i<=100; i++) {
			if(i%5 == 0) {
				suma+=i;
				System.out.println(i);
				numeroMultiplos++;
			}
		}
		System.out.println("Número completo de múltiplos de 5 entre 1 y 100 es: " + numeroMultiplos);
		System.out.println("Suma de todos los múltiplos de 5 entre 1 y 100 es: " + suma);

		/*4.  Calcule el mínimo y el máximo de una serie de números enteros positivos introducidos por
		 *  el usuario. Cuando el usuario introduzca un número negativo se considerará que el anterior
		 *  a este es el último número.
		 */
		System.out.println("EJ 4. -------------------------------");
		
		ArrayList<Integer> serie = new ArrayList<>();
		
		for(int i=0; i<10;i++)
			serie.add(i);
		
		Ejercicios2 ej = new Ejercicios2();
		
		System.out.println(ej.minMaxSerie(serie));
		
		//5.Muestre por pantalla la tabla de multiplicar de los 10 primeros números naturales. 
		
		System.out.println("EJ 5. -------------------------------");
		
		for(int i=0; i<=10 ; i++) {
			System.out.println("10*" + i + "=" + 10*i);
		}
		
		//6.Muestre por pantalla la lista de los 100 primeros números primos.
		System.out.println("EJ 5. -------------------------------");
		
		ArrayList<Integer> primos = new ArrayList<>();
		int numero = 2;
		while(primos.size()<=100) {
			if (esPrimo(numero)) {
                primos.add(numero);
            }
            numero++;
		}
		
		System.out.println("La lista de los 100 primeros numeros primos es: " + primos);
		
		
		
		
		
	}

}
