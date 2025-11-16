package es.upm.aled.buffer;

public class Buffer <Tipo>{
	
	private Tipo dato = null;
	
	// el buffer sirve para sincronizar a dos agentes distintos que tienen tareas diferentes pero 
	
	// en este ejemplo la capacidad del buffer es de 1.
	// hay dos tareas distintas GUARDAR Y RECOGER.
	 
	
	public synchronized void store (Tipo dato) { // este método va a almacenar cosas
		// si el buffer está vacío almacenamos
		try {
			
			// ponemos un while en vez de un if porque al despertar a todos alomejor se vuelven a despertar threads que tienen que llenar y nos interesa que se vuelvan a dormir! 

		while (dato!=null) { // si el buffer está lleno se queda esperando cuando deja de estar lleno se almacena. 
			wait();
		}
		this.dato=dato; // almacenamos el dato.
		notifyAll(); // avisa a todos los threads (los que llenan y los que sacan) y los que tienen que sacar uno de ellos sacará porque el dato está lleno, el resto se van a volver a dormir.
		} catch (InterruptedException e) {
			
		}
	}
	
	
	public synchronized Tipo retrieve() {
		Tipo aDevolver=null;
		
		// si hay algo metido recuperamos
		
			try {
				// ponemos un while en vez de un if porque al despertar a todos alomejor se vuelven a despertar threads que tienen que sacar y nos interesa que se vuelvan a dormir! 

				while(dato==null) {
				wait();  // si el buffer está vacío nos quedamos esperando. Cuando deje de estar vacío ya podremos obtener el dato.
			} 
				aDevolver=dato;
				dato=null;
				notifyAll(); // avisa a todos los threads (tanto los que llenan como los que sacan), de los que tiene que llenar llenarán porque la caja está vacía y el resto se duermen otra vez. 
				
			}catch (InterruptedException e) {
				
			}
		
		return aDevolver; // devolvemos el dato
		
	}
	
	
	

}
