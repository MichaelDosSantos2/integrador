package INTEGRADOR;

public class Envio {
int codigoEnvio;
private Chofer chofer;// agregacion
private Vehiculo vehiculo;// agregacion 
public void choferAsignado(Chofer chofer ) {
	this.chofer=chofer;
}
	public void vehiculoAsignado(Vehiculo vehiculo) {
	this.vehiculo=vehiculo;
}
private Cliente cliente; // asociacion
private DocumentoEnvio documentoEnvio; //composicion
	public Envio(int codigoEnvio,  Cliente cliente, String descripcionMercaderia, double pesoKg) {
		this.documentoEnvio = new DocumentoEnvio(descripcionMercaderia, pesoKg);
		this.codigoEnvio=codigoEnvio;
		this.cliente=cliente;
	}

	public int getCodigoEnvio() {
		return codigoEnvio;
	}

	public Cliente getClientecliente() {
		return cliente;
	}

	public void mostrarInfo() {
		System.out.println("nombre del Chofer " + chofer.getNombre()+chofer.getLicenciaConducir());
		System.out.println("Vehiculo asignado " + vehiculo.getModelo()+ vehiculo.getPatente());
		System.out.println("cliente " + cliente.getCUIT()+ cliente.getRazonSocial());
		System.out.println("documento de envio " + documentoEnvio.getDescripcionMercaderia()+ documentoEnvio.getPesoKg());
		
	}
	
}
	



