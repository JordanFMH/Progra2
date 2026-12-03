package com.clase.interfaces.ejercicio;

public class Cliente implements Canales{
	
	private String nombre;
	private String apellido;
	private String correo;
    private String telefono;
    private String cuentaN;
    private float monto;
    
    public Cliente(String nombre, String apellido, String correo, String telefono, String cuentaN, float monto) {
    	this.nombre = nombre;
    	this.apellido = apellido;
    	this.correo = correo;
    	this.telefono = telefono;
    	this.cuentaN = cuentaN;
    	this.monto = monto;
    }
    
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getCuenta() {
		return cuentaN;
	}
	public void setCuenta(String cuentaN) {
		this.cuentaN = cuentaN;
	}

	public float getMonto() {
		return monto;
	}

	public void setMonto(float monto) {
		this.monto = monto;
	}
	
	public float retirarDinero(float retiro) {
		retiro = monto - retiro;
		return retiro;
	}
	
	public void canal() {

	}
}
