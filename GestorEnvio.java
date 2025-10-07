package INTEGRADOR;

public class GestorEnvio extends Empleado {

	public GestorEnvio(String nombre, int dni, String puesto, double salario) {
		super(nombre, dni, puesto, salario);
	}
		@Override
		public void mostraoInfo() { 
			System.out.println("puesto del empleado " + puesto + " salario " + salario);
		}
	public void asignarChofer(Chofer chofer, Envio envio) {
		envio.choferAsignado(chofer);
		System.out.println("chofer asignado es " + chofer.getNombre() + chofer.getDni());
}
	public void asignarChofer(Vehiculo vehiculo, Envio envio, Chofer chofer) {// dependencia
		envio.choferAsignado(chofer);
	envio.vehiculoAsignado(vehiculo);
	System.out.println("Vehiculo  asignado es al chofer " + chofer.getNombre() + chofer.getDni() + vehiculo.getModelo() + vehiculo.getPatente());

	}
	
	
}