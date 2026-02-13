package BusquedaBinaria;
import java.util.Scanner;

public class DatosBusqueda {

	//atributos
	private int A [] = {1,2,3,4,5,6,7,8,9,10};
	private int primo, ultimo, dato;
	private int mezzo = 0;
	private boolean trovato = false;
	
	//constructor vacio
	 public DatosBusqueda() {
		    
	    }
	 
	 //metodo
	 public void recorrido() {
		 Scanner leer = new Scanner(System.in);
		 //para pararlo en 0
		 while (true) {
		        System.out.println("Escribe el número que quieres buscar (0 para salir): ");
		        dato = leer.nextInt();
		        
		        if (dato == 0) {
		            System.out.println("Ci vediamo");
		            break;
		        }
		        
		 primo = 0;
		 ultimo = A.length - 1;
		 trovato = false;
		 while(primo <= ultimo && !trovato) {
			 mezzo = (primo + ultimo)/2;
			 
			 if(A[mezzo]==dato) {
				 trovato = true;
				 
				// el dato buscado es menor que la mitad, entonces descartamos la mitad derecha 
			 }else if(dato < A[mezzo]) {
				 ultimo = mezzo -1;
				 
				// Sino el dato buscado es mayor, quitamos la mitad izquierda 
			 }else{ primo = mezzo + 1;
			 
			 }
		 }
		 
		 if(trovato) {
			 System.out.println("El número " + dato + " esta en la posición : " + mezzo);
		 }else{
			 System.err.println("El " + dato + " no esta en el Array");
		 }

	 }
		 leer.close();	 
   }	  
}
