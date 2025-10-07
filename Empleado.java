package INTEGRADOR;

public class Empleado extends Persona {//herencia

	public Empleado(String nombre, int dni,String puesto, double salario) {//se agregan los atributo heredado y nuevo
		super(nombre, dni); //super es el constructor heredado queda asi
		this.puesto=puesto;// this son atributos nuevo de esta clase
		this.salario=salario;
		}
	@Override
	public void mostraoInfo() { //sobre escritura?
		System.out.println("nombre del emleado " + nombre + " DNI " + dni + " puesto del empleado " + puesto + " salario " + salario);
	}

String puesto;
double salario;
//hacer getter y setter// hacer getter y setter
public String getPuesto() {
	return puesto;
}
public double getSalario() {
	return salario;
}
}

