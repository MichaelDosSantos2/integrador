package INTEGRADOR;

public class DocumentoEnvio {
String descripcionMercaderia;
double pesoKg;
public DocumentoEnvio(String descripcionMercaderia, double pesoKg) {
	this.descripcionMercaderia=descripcionMercaderia;
	this.pesoKg=pesoKg;
}
public String getDescripcionMercaderia() {
	return descripcionMercaderia;
}
public double getPesoKg() {
	return pesoKg;
}
}