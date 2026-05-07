package Ejercico10;

public class Ejercico10 {

	public static void main(String[] args) {
		static Scanner entrada = new Scanner(System.in);
	    static double precio;
	    static String nombre;
	    public static void main(String[] args) 
	    pedirDatos( precio, nombre );
	     
	    }

	    private static void imprimirEtiqueta( String nombre, double precio ) {
	        
	        System.out.println("PRODUCTO: " + nombre);
	        System.out.println("PRECIO: " + precio);
	        
	    }

	    private static void pedirDatos(double precio, String nombre) {
	    
	        do { 
	            System.out.println("ingrese el nombre del producto: ");
	             nombre = entrada.next();
	            
	            System.out.println("ingrese el precio del producto y que sea mayor que 0: ");
	             precio = entrada.nextDouble();
	        
	            } while(precio < 0 || nombre  == " "  );
	     
	        imprimirEtiqueta(nombre, precio);
		

	}

}
