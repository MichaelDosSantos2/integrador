package INTEGRADOR;

public class Principal {

	public static void main(String[] args) {

		
	Empleado empleado1 = new Empleado("pepe", 2134568, "gerente" , 234.576);
	Chofer chofer = new Chofer("Manu " , 2345890 , " chofer ", 7897.643 ,987654343);
	GestorEnvio gestorEnvio = new GestorEnvio("juan ", 5463789, "encargado ", 37354.957);
	Empleado[] empleado = {empleado1,chofer, gestorEnvio };
	
	for(int i =0; i<3; i++ ) {
		empleado[i].mostraoInfo(); 
	}
	Vehiculo vehiculo = new Vehiculo(123, " ford ");
Cliente cliente=new Cliente("ceci " , 2064837541);
Envio envio= new Envio(1111111,  cliente, " papas ", 446.44);
gestorEnvio.asignarChofer(vehiculo, envio, chofer);
envio.mostrarInfo();
}
}