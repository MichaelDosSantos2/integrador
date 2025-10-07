package INTEGRADOR;

public class Vehiculo {
int patente;
String modelo;
public Vehiculo(int patente, String modelo) {
	this.patente=patente;
	this.modelo=modelo;

}
public int getPatente() {
	return patente;
}
public String getModelo() {
	return modelo;
}
}
