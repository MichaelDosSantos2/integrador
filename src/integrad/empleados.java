package integrad;

public class empleados extends Persona{
String sector;

public empleados(String sector, String nombre,int DNI) {
	super(nombre,DNI);
	this.sector=sector;
	
}
public void mostrarInfo() {
	System.out.print("el sector designado " + sector + " Nombre " + nombre + " DNI " + DNI);
}
}