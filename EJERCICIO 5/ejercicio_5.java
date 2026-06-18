import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.IOException;

public class ejercicio_5 extends JFrame {
    private JTextArea areaTexto;
    private JButton btnCargarArchivo;

    public ejercicio_5() {
        setTitle("Lector de Archivos (GUI)");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(areaTexto);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Contenido del archivo:"));

        btnCargarArchivo = new JButton("Buscar y Leer Archivo...");
        JPanel panelSuperior = new JPanel();
        panelSuperior.add(btnCargarArchivo);

        add(panelSuperior, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        btnCargarArchivo.addActionListener(e -> leerArchivo());
    }

    private void leerArchivo() {
        JFileChooser selectorArchivos = new JFileChooser();
        int resultado = selectorArchivos.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            try (FileInputStream fis = new FileInputStream(selectorArchivos.getSelectedFile());
                 InputStreamReader isr = new InputStreamReader(fis);
                 BufferedReader br = new BufferedReader(isr)) {
                
                areaTexto.setText(""); 
                String linea;
                
                while ((linea = br.readLine()) != null) {
                    areaTexto.append(linea + "\n");
                }
                
                JOptionPane.showMessageDialog(this, "Archivo leído con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo leer el archivo.\n" + ex.getMessage(), "Error de Lectura", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ejercicio_5().setVisible(true));
    }

}