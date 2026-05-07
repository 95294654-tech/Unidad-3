package ejercicio12;

import java.util.Scanner;

public class ejercicio12 {
	
		static Scanner entrada = new Scanner(System.in);
	    static double resultado = 0;
	    static int resultadoInt;
	    
	    public static void main(String[] args) {
	    fraccionaria();
	    System.out.println("El resultado fraccionario es "+ resultado);
	    
	    }
	    static private double fraccionaria() {
	        
	        System.out.println("BIENVENIDO");
	        System.out.println("Ingrese un numero: ");
	        resultado = entrada.nextDouble();
	        
	        resultadoInt = (int)resultado;
	        resultado = resultado - resultadoInt;
	        return resultado;
		
		

	}

}
