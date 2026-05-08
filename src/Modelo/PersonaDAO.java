package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PersonaDAO {
    
    public boolean guardar(Persona persona) {
        String sql = "INSERT INTO personas(nombre, edad, telefono, direccion, estado_civil, alergias, sexo, rol, matricula, materia) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = ConexionBD.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, persona.nombre);
            ps.setInt(2, persona.edad);
            ps.setString(3, persona.telefono);
            ps.setString(4, persona.direccion);
            ps.setString(5, persona.estadoCivil);
            ps.setString(6, persona.alergias);
            ps.setString(7, persona.sexo);
            ps.setString(8, persona.rol);
            if (persona instanceof Alumno alumno) {

                ps.setString(9, alumno.getMatricula());
                ps.setString(10, "N/A");

            } else if (persona instanceof Profesor maestro) {

                ps.setString(9, "N/A");
                ps.setString(10, maestro.getMateria());

            }

            ps.executeUpdate();
            System.out.println("Registro guardado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    public ArrayList<Object[]> listarPersonas() {
    String sql = "SELECT * FROM personas";

    try {
        Connection con = ConexionBD.conectar();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        ArrayList<Object[]> lista = new ArrayList<>();

        while (rs.next()) {
            Object[] fila = {
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getInt("edad"),
                rs.getString("telefono"),
                rs.getString("direccion"),
                rs.getString("estado_civil"),
                rs.getString("alergias"),
                rs.getString("sexo"),
                rs.getString("rol"),
                rs.getString("matricula"),
                rs.getString("materia")
            };
            lista.add(fila);
        }

        return lista;

    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
    }
}