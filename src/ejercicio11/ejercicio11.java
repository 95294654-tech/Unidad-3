package ejercicio11;

import java.util.Scanner;

 public class ejercicio11 {
	 static Scanner entrada = new Scanner (System.in);
	 static int saldoActual= 0;
	 static int depositarDinero= 0;
	 static int retirarDinero= 0;
	 static String opcion;

public static void main(String[] args) {
	
	verSaldo();
	depositarDinero();
	retirarDinero();
	mostrarMenu();
	ingresarSalida();
	validarIngreso();
	
}

private static void verSaldo() {
	System.out.println("el saldo es ");
	
	
}
private static void retirarDinero() {
	System.out.println("cuento va a retirar");
	retirarDinero = entrada.nextInt();
}

private static void depositarDinero() {
	System.out.println("cuento va a depositar");
	depositarDinero = entrada.nextInt();
}
private static void validarIngreso() {
	while (saldoActual < 0 || retirarDinero > 500 ) {
		System.out.println("puntaje incorecto . intentelo de nuevo");
		saldoActual = entrada.nextInt();
	}
	}
	

private static void ingresarSalida() {
 System.out.println("a finalizado adios");
	
}

 private static void mostrarMenu() {
	System.out.println("================");
	System.out.println("     MENU       ");
	System.out.println("================");
    System.out.println("SELECCIONE UNA OPCION");
    System.out.println("1- VER SALDO");
    System.out.println("2- DEPOSISTAR DINERO");
    System.out.println("3- RETIRAR DINERO");
    System.out.println("4- SALIR");
    
    opcion = entrada.next();
	
	if (opcion == 1) {
		
		verSaldo();
		
	}else if (opcion == 2 ) {
	
		depositarDinero();
	
	}else if (opcion == 3) {
	
		retirarDinero();

	}else if (opcion == 4) {
		ingresarSalida();
	
	
while (opcion != 4);

 }
}
}
