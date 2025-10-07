package INTEGRADOR;

public class Persona {

	String nombre;
	int dni;// hacer getter 
	
	public String getNombre() {
		return nombre;
	}
	public int getDni() {
		return dni;
	}
	public Persona(String nombre, int dni) {//cotructor
		this.nombre=nombre;
		this.dni=dni;
	}
	public void mostraoInfo() {//metodo
		System.out.println("nombre del empleado " + nombre + "DNI " + dni);
	}
}
