package INTEGRADOR;

public class Chofer extends Empleado {//herencia

	public Chofer(String nombre, int dni, String puesto, double salario, int licenciaConducir) {
		super(nombre, dni, puesto, salario);
		 this.licenciaConducir=licenciaConducir;
	}
		 public void mostraoInfo() { //sobre escritura?
				System.out.println("nombre del emleado " + nombre + " DNI " + dni + " puesto del empleado " + puesto + " salario " + salario + " licencia de canducir " + licenciaConducir );
			};
	
		 int licenciaConducir;// hacer getter y setter?
		 public int getLicenciaConducir() {
			 return licenciaConducir;
		 }
}
