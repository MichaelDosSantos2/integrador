package integrad;

public class Persona {
String nombre;
int DNI;
public Persona(String nombre,int DNI) {
	this.nombre=nombre;
	this.DNI=DNI;
}
public void mostrarInfo() {
	System.out.println("Nombre " + nombre + " DNI " + DNI);
}

public String getNombre() {
	return nombre;
}

public void setNombre(String nombre) {
	if(nombre!=null&&! nombre.isEmpty()) {
	this.nombre = nombre;
}else {
}
}}