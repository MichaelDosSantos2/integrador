package INTEGRADOR;

public class Cliente {
String razonSocial;
int CUIT;
public Cliente(String razonSocial, int CUIT) {
	this.razonSocial=razonSocial;
	this.CUIT=CUIT;// hacer getter y setter
}
public String getRazonSocial() {
	return razonSocial;
}
public int getCUIT() {
	return CUIT;
}
}
