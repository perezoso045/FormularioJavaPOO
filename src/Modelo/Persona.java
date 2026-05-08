package Modelo;

public abstract class Persona {

  protected String nombre;
  protected int edad;
  protected String telefono;
  protected String sexo;
  protected String direccion;
  protected String alergias;
  protected String estadoCivil;
  protected String rol;
  
  public Persona (String nombre, int edad, String telefono, String sexo, String direccion, String alergias, String estadoCivil, String rol) {
    this.nombre = nombre;
    this.edad = edad;
    this.telefono = telefono;
    this.sexo = sexo;
    this.direccion = direccion;
    this.alergias = alergias;
    this.estadoCivil = estadoCivil;
    this.rol = rol;
  }

  public Persona(int edad, String nombre, String sexo, String direccion, String alergias, String estadoCivil, String rol) {
    this.nombre = nombre;
    this.edad = edad;
    this.telefono = "N/A"; // Valor por defecto
    this.sexo = sexo;
    this.direccion = direccion;
    this.alergias = alergias;
    this.estadoCivil = estadoCivil;
    this.rol = rol;
  }
  
  public Persona(String nombre, int edad, String telefono, String sexo, String direccion, String estadoCivil, String rol) {
    this.nombre = nombre;
    this.edad = edad;
    this.telefono = telefono;
    this.sexo = sexo;
    this.direccion = direccion;
    this.alergias = "N/A"; // Valor por defecto
    this.estadoCivil = estadoCivil;
    this.rol = rol;
  }
  public abstract String mostrarInformacion();
}

