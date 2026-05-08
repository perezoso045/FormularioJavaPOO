package Modelo;

public class Profesor extends Persona {
  private String materia;

  public Profesor(String nombre, int edad, String telefono, String sexo, String direccion, String alergias, String estadoCivil, String materia) {
    super(nombre, edad, telefono, sexo, direccion, alergias, estadoCivil);
    this.materia = materia;
  }
  public Profesor(int edad, String nombre, String sexo, String direccion, String alergias, String estadoCivil, String materia) {
    super(edad, nombre, sexo, direccion, alergias, estadoCivil, "Profesor");
    this.materia = materia;
  }
  public Profesor(String nombre, int edad, String telefono, String sexo, String direccion, String estadoCivil, String materia) {
    super(nombre, edad, telefono, sexo, direccion, estadoCivil, "Profesor");
    this.materia = materia;
  }
  public String getMateria() {
    return materia;
  }
  @Override
    public String mostrarInformacion() {
        return "Maestro: " + nombre +
               "\nEdad: " + edad +
               "\nTeléfono: " + telefono +
               "\nMateria: " + materia;
    }
}