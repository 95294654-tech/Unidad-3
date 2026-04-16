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
    
    
   
    
    
    

}

private static void retirarDinero() {
	// TODO Auto-generated method stub
	
}

private static void depositarDinero() {
	// TODO Auto-generated method stub
	
}

private static void verSaldo() {
	// TODO Auto-generated method stub
	
}

}
