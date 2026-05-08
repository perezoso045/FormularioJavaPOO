package vista;

import javax.swing.*;

import Controlador.PersonaControlador;

import java.awt.*;


public class Formulario extends JFrame {

    private JTextField txtNombre;
    private JTextField txtEdad;
    private JComboBox<String> cbSexo;
    private JTextField txtDireccion;
    private JTextArea txtAlergias;
    private JTextField txtTelefono;
    private JComboBox<String> cbEstadoCivil;
    private JComboBox<String> rol;
    private JTextField txtMatricula;
    private JTextField txtMateria;

    private JButton btnGuardar;

    public Formulario() {
        setTitle("Formulario de Persona");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(12, 2, 5, 5));

        // Campos
        panel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panel.add(txtNombre);

        panel.add(new JLabel("Edad:"));
        txtEdad = new JTextField();
        panel.add(txtEdad);

        panel.add(new JLabel("Sexo:"));
        cbSexo = new JComboBox<>(new String[]{"Masculino", "Femenino", "Otro"});
        panel.add(cbSexo);

        panel.add(new JLabel("Dirección:"));
        txtDireccion = new JTextField();
        panel.add(txtDireccion);

        panel.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        panel.add(txtTelefono);

        panel.add(new JLabel("Alergias:"));
        txtAlergias = new JTextArea(3, 10);
        panel.add(new JScrollPane(txtAlergias));

        panel.add(new JLabel("Estado civil:"));
        cbEstadoCivil = new JComboBox<>(new String[]{
                "Soltero/a", "Casado/a", "Divorciado/a", "Viudo/a"
        });
        panel.add(cbEstadoCivil);

        panel.add(new JLabel("Rol:"));
        rol = new JComboBox<>(new String[]{
                "Alumno", "Profesor"
        });
        panel.add(rol);

        JLabel lblMatricula = new JLabel("Matrícula:");
        panel.add(lblMatricula);
        txtMatricula = new JTextField(15);
        panel.add(txtMatricula);

        JLabel lblMateria = new JLabel("Materia:");
        panel.add(lblMateria);
        txtMateria = new JTextField(15);
        panel.add(txtMateria);
        txtMateria.setVisible(false);

        rol.addActionListener(e -> {
            if(rol.getSelectedItem().toString().equals("Alumno")) {
                lblMatricula.setVisible(true);
                lblMateria.setVisible(false);
                txtMatricula.setVisible(true);
                txtMateria.setVisible(false);
            } else if(rol.getSelectedItem().toString().equals("Profesor")) {
                lblMatricula.setVisible(false);
                lblMateria.setVisible(true);
                txtMatricula.setVisible(false);
                txtMateria.setVisible(true);
            }
        });

        btnGuardar = new JButton("Guardar");
        panel.add(new JLabel());
        panel.add(btnGuardar);

        JButton btnVerRegistros = new JButton("Ver registros");
        panel.add(new JLabel());
        panel.add(btnVerRegistros);

        btnVerRegistros.addActionListener(e -> {
        new ListaPersonas();
        });

        add(panel, BorderLayout.CENTER);


        btnGuardar.addActionListener(e -> {
            String nombre = txtNombre.getText();  
            String edadTexto = txtEdad.getText();
            String sexo = cbSexo.getSelectedItem().toString();
            String direccion = txtDireccion.getText();
            String telefono = txtTelefono.getText();
            String alergias = txtAlergias.getText();
            String estadoCivil = cbEstadoCivil.getSelectedItem().toString();
            String rolSeleccionado = rol.getSelectedItem().toString();
            String matricula = txtMatricula.getText();
            String materia = txtMateria.getText();        
             
            if(nombre.isEmpty() ||
               edadTexto.isEmpty() ||
               direccion.isEmpty() || (telefono.isEmpty() && alergias.isEmpty())||(materia.isEmpty() && matricula.isEmpty())) {
            
                JOptionPane.showMessageDialog(
                    null,
                    "Complete todos los campos obligatorios",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );           
                return;
            }

            int edad;
            try {
                edad = Integer.parseInt(edadTexto);
            } catch(NumberFormatException ex) {
            
                JOptionPane.showMessageDialog(
                    null,
                    "La edad debe ser numérica",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            
                return;
            }
            PersonaControlador controlador = new PersonaControlador();
            if(controlador.guardarPersona(nombre,edad,telefono,direccion,estadoCivil,alergias,sexo,rolSeleccionado,matricula,materia
            )){
                JOptionPane.showMessageDialog(
                null,
                "Registro guardado con éxito",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
                );

                //limpiar campos
                txtNombre.setText("");
                txtEdad.setText("");
                txtTelefono.setText("");
                txtDireccion.setText("");
                txtAlergias.setText("");
                cbSexo.setSelectedIndex(0);
                cbEstadoCivil.setSelectedIndex(0);
                rol.setSelectedIndex(0);
                txtMatricula.setText("");
                txtMateria.setText("");

            }

            
        });
    }
};