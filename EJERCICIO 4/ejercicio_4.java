import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class Programador {
    String nombre;
    String apellidos;

    public Programador(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    @Override
    public String toString() {
        return nombre + " " + apellidos;
    }
}

class EquipoMaratonProgramacion {
    String nombreEquipo;
    String universidad;
    String lenguajeProgramacion;
    int tamanoEquipo;
    ArrayList<Programador> programadores;

    public EquipoMaratonProgramacion(String nombreEquipo, String universidad, String lenguajeProgramacion, int tamanoEquipo) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;
        this.tamanoEquipo = tamanoEquipo;
        this.programadores = new ArrayList<>();
    }

    public static void validarCampos(String... campos) throws Exception {
        for (String campo : campos) {
            if (campo == null || campo.trim().isEmpty()) {
                throw new Exception("Error: Todos los campos de texto son obligatorios.");
            }
        }
    }

    public void anadirProgramador(Programador p) throws Exception {
        if (programadores.size() >= tamanoEquipo || programadores.size() >= 3) {
            throw new Exception("Error: El equipo ya está lleno (Máximo " + Math.min(tamanoEquipo, 3) + " integrantes).");
        }
        programadores.add(p);
    }
}

public class ejercicio_4 extends JFrame {
    private JTextField txtNombreEquipo, txtUniversidad, txtLenguaje, txtNombreProg, txtApellidoProg;
    private JComboBox<Integer> cbTamanoEquipo;
    private JTextArea areaResultado;
    private EquipoMaratonProgramacion equipo;
    private JButton btnCrearEquipo, btnAnadirProg;

    public ejercicio_4() {
        setTitle("Registro - Equipo Maratón (GUI)");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtNombreEquipo = new JTextField();
        txtUniversidad = new JTextField();
        txtLenguaje = new JTextField();
        cbTamanoEquipo = new JComboBox<>(new Integer[]{1, 2, 3});
        
        txtNombreProg = new JTextField();
        txtApellidoProg = new JTextField();

        panelFormulario.add(new JLabel("Nombre del Equipo:"));
        panelFormulario.add(txtNombreEquipo);
        panelFormulario.add(new JLabel("Universidad:"));
        panelFormulario.add(txtUniversidad);
        panelFormulario.add(new JLabel("Lenguaje:"));
        panelFormulario.add(txtLenguaje);
        panelFormulario.add(new JLabel("Tamaño del equipo:"));
        panelFormulario.add(cbTamanoEquipo);
        panelFormulario.add(new JLabel("Nombre del Programador:"));
        panelFormulario.add(txtNombreProg);
        panelFormulario.add(new JLabel("Apellido del Programador:"));
        panelFormulario.add(txtApellidoProg);

        JPanel panelBotones = new JPanel();
        btnCrearEquipo = new JButton("Crear Equipo");
        btnAnadirProg = new JButton("Añadir Programador");
        btnAnadirProg.setEnabled(false); // Se activa después de crear el equipo
        
        panelBotones.add(btnCrearEquipo);
        panelBotones.add(btnAnadirProg);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);

        add(panelFormulario, BorderLayout.NORTH);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnCrearEquipo.addActionListener(e -> {
            try {
                // Aquí usamos el método que exige el ejercicio para validar
                EquipoMaratonProgramacion.validarCampos(txtNombreEquipo.getText(), txtUniversidad.getText(), txtLenguaje.getText());
                int tamano = (Integer) cbTamanoEquipo.getSelectedItem();
                
                equipo = new EquipoMaratonProgramacion(txtNombreEquipo.getText(), txtUniversidad.getText(), txtLenguaje.getText(), tamano);
                
                areaResultado.setText("¡Equipo '" + equipo.nombreEquipo + "' creado exitosamente!\n");
                areaResultado.append("Universidad: " + equipo.universidad + " | Lenguaje: " + equipo.lenguajeProgramacion + "\n\n");
                
                btnAnadirProg.setEnabled(true);
                btnCrearEquipo.setEnabled(false); 
            } catch (Exception ex) {
                // Si hay error (ej. campos vacíos), salta una ventana de error
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Validación", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnAnadirProg.addActionListener(e -> {
            try {
                EquipoMaratonProgramacion.validarCampos(txtNombreProg.getText(), txtApellidoProg.getText());
                Programador p = new Programador(txtNombreProg.getText(), txtApellidoProg.getText());
                
                equipo.anadirProgramador(p);
                areaResultado.append("-> Programador añadido: " + p.toString() + "\n");
                
                // Limpiar campos de texto del programador
                txtNombreProg.setText("");
                txtApellidoProg.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ejercicio_4().setVisible(true));
    }
}