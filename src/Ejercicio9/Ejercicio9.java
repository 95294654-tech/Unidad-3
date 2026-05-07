 package Ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {
	
	static Scanner entrada = new Scanner (System.in);	
	static int  entradaPuntaje;
	static int puntajeMax = 0;
	static int puntaje1= 0;
	static String opcion;
	
	public static void main(String[] args) {

	ejecutarMenu();
	ingresadoSalida();
	}

		private static void registrarPuntaje() { 
		System.out.println("INGRESE SU PUNTAJE");
		puntaje1 = entrada.nextInt();
}
		 private static void mostrarMejorPuntaje() {
		
		if (entradaPuntaje > puntajeMax  ) {
		 	puntajeMax   < entradaPuntaje ;
			  System.out.println("EL PUNTAJE MAS ALTO ES " + puntajeMax);
		}
	}	
		
		private static void validarIngreso() {
		while (puntaje1 < 0 || puntaje1 > 500 ) {
			System.out.println("puntaje incorecto . intentelo de nuevo");
			puntaje1 = entrada.nextInt();
		}
		}
	
		private static void ingresadoSalida() {
			System.out.println("a finalizado Adios");
		
	}	

	private static void ejecutarMenu () {
		System.out.println("seleccione una opcion");
		System.out.println("1-registrar puntaje ");
		System.out.println("2-mostrarMejorPuntaje");
		System.out.println("3-mostrar mejor puntaje");
		System.out.println("4-salir");
		    
		opcion = entrada.next();
		
		if (opcion == 1) {
			registrarPuntaje();
			validarIngreso();
		}else if (opcion ==2 ) {
		mostrarMejorPuntaje();
		}else if (opcion ==3) {
			ingresadoSalida ();
		}
		
	while (opcion !=3 ) {
		
	}
	} 
			
		
		
	
	
		}
	

	


