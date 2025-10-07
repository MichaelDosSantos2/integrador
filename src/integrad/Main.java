package integrad;

public class Main {
	public static void main(String[] args) {
Persona pers = new Persona("pepe", 36657745); 
pers.mostrarInfo();
 empleados empleado= new empleados("costura " , " juan ", 73728283);
empleado.mostrarInfo();
Maquina maquina = new Maquina(7777, "recta");
maquina.mostrarInfo();

produccion produc = new produccion(empleado,maquina,222222);
produc.mostrarInfo();
	}
}