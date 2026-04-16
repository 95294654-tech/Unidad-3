package ejercicio13;

import java.util.Iterator;
import java.util.Scanner;

public class ejercicio13 {

	public static void main(String[] args) {
	
		Scanner entrada = new Scanner (System.in);
		
		System.out.println("ingrese una frase");
		String frase =entrada.nextLine().toLowerCase();
		
		int cantidadeCaracteres = frase.length();
		int sumaVocales = 0;
		
		for (int i = 0; i < cantidadeCaracteres; i++) {
			
			if (frase.charAt( i ) == 'a' || 
				frase.charAt( i ) == 'e' ||
				frase.charAt( i ) == 'i' ||
				frase.charAt( i ) == 'o' ||
				frase.charAt( i ) == 'u') {
				sumaVocales++;
			}
			
		}
		
		System.out.println("La cantidad de vocales es: " + sumaVocales);
		}
		
		
	}


