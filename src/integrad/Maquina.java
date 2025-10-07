package integrad;

public class Maquina {
int id;
String tipo;
public Maquina(int id, String tipo) {
	this.id=id;
	this.tipo=tipo;
	
}
public void mostrarInfo() {
	System.out.println(" ID de la maquina " + id + " tipo de maquina " + tipo);
}
}
