package Controlador;

import java.util.ArrayList;

import Modelo.Alumno;
import Modelo.Profesor;
import Modelo.Persona;
import Modelo.PersonaDAO;

public class PersonaControlador {

    private PersonaDAO personaDAO;

    public PersonaControlador() {
        personaDAO = new PersonaDAO();
        
    }
    
    public boolean guardarPersona(
            String nombre,
            int edad,
            String telefono,
            String direccion,
            String estadoCivil,
            String alergias,
            String sexo,
            String rol,
            String matricula,
            String materia
    ) {
        Persona persona = null;
        if(rol.equals("Alumno")){
            if(telefono.isEmpty()){
                persona = new Alumno(edad, nombre,sexo, direccion, alergias, estadoCivil, matricula);
              }       
            else if(alergias.isEmpty()) {
                persona = new Alumno(nombre, edad, telefono, sexo, direccion, estadoCivil, matricula);
            }else  {
                persona = new Alumno(nombre, edad, telefono, sexo, direccion, alergias, estadoCivil, matricula);
              }
              
          }
        else if(rol.equals("Profesor")){
            if(telefono.isEmpty()){
                persona = new Profesor(edad,nombre, sexo, direccion, alergias, estadoCivil, materia);
            }       
            else if(alergias.isEmpty()) {
                persona = new Profesor(nombre, edad, telefono, sexo, direccion, estadoCivil, materia);
            }else  {
                  persona = new Profesor(nombre, edad, telefono, sexo, direccion, alergias, estadoCivil, materia);
              }
          }
          
        boolean opc =personaDAO.guardar(persona);
        return opc;      
    }

    public ArrayList<Object[]> listarPersonas() {
    return personaDAO.listarPersonas();
}
}
