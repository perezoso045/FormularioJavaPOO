package vista;
import Controlador.PersonaControlador;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ListaPersonas extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private PersonaControlador controlador;

    public ListaPersonas() {
        controlador = new PersonaControlador();
        setTitle("Registros guardados");
        setSize(900, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Edad");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Dirección");
        modelo.addColumn("Estado civil");
        modelo.addColumn("Alergias");
        modelo.addColumn("Sexo");
        modelo.addColumn("Rol");
        modelo.addColumn("Matrícula");
        modelo.addColumn("Materia");

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll);

        
        ArrayList<Object[]> lista = controlador.listarPersonas();

        for (Object[] fila : lista) {
            modelo.addRow(fila);
        }
        setVisible(true);
    }
}