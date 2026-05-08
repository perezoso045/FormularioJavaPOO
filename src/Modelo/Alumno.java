package Modelo;

public class Alumno extends Persona{
  public String matricula;

  public Alumno(String nombre, int edad, String telefono, String sexo, String direccion, String alergias, String estadoCivil, String matricula) {
    super(nombre, edad, telefono, sexo, direccion, alergias, estadoCivil, "Alumno");
    this.matricula = matricula;
  }
  public Alumno(int edad, String nombre, String sexo, String direccion, String alergias, String estadoCivil, String matricula) {
    super(edad, nombre, sexo, direccion, alergias, estadoCivil, "Alumno");
    this.matricula = matricula;
  }
  public Alumno(String nombre, int edad, String telefono, String sexo, String direccion, String estadoCivil, String matricula) {
    super(nombre, edad, telefono, sexo, direccion, estadoCivil, "Alumno");
    this.matricula = matricula;
  }
  public String getMatricula() {
    return matricula;
  }
  
  @Override
    public String mostrarInformacion() {
        return "Alumno: " + nombre +
               "\nEdad: " + edad +
               "\nTeléfono: " + telefono +
               "\nMatrícula: " + matricula;
    }
}

