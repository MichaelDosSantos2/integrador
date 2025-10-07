package integrad;

public class produccion {
private empleados empleado;
private Maquina maquina;
public int odenProduccion;
public Maquina getMaquina() {
	return maquina;
}
public void setMaquina(Maquina maquina) {
	this.maquina = maquina;
}
public empleados getEmpleado() {
	return empleado;
}
public void setEmpleado(empleados empleado) {
	this.empleado = empleado;
}
public void mostrarInfo() {
	System.out.println("Maquina " + maquina.tipo + "Empleado " + empleado.nombre);
}
public produccion( empleados empleado, Maquina maquina, int odenProduccion) {
	
	this.empleado = empleado;
	this.maquina=maquina;
	this.odenProduccion= odenProduccion;
}
}
