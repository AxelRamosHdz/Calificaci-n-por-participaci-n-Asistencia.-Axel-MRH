package interfaz;

/**
 *
 * @author axelr
 * 24580026
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistroEstudiantes extends JFrame implements ActionListener {

    private JLabel lblNombre, lblMatricula, lblPromedio, lblCarrera, lblTurno, lblServicios;
    private JTextField tfNombre, tfMatricula, tfPromedio;
    private JComboBox<String> cmbCarrera;
    private JRadioButton rbMatutino, rbVespertino, rbNocturno;
    private ButtonGroup bgTurno;
    private JCheckBox chkBiblioteca, chkDeportes, chkCafeteria;
    private JButton btnRegistrar;
    private JTextArea areaRegistros;
    private JScrollPane scroll;
    private JMenuBar menuBar;
    private JMenu menuArchivo;
    private JMenuItem miNuevo, miLimpiar, miExportar, miSalir;

    public RegistroEstudiantes() {
        setLayout(null);
        setTitle("Sistema de Registro de Estudiantes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        menuArchivo = new JMenu("Archivo");
        menuBar.add(menuArchivo);
        miNuevo = new JMenuItem("Nuevo registro");
        miLimpiar = new JMenuItem("Limpiar lista");
        miExportar = new JMenuItem("Exportar");
        miSalir = new JMenuItem("Salir");
        miNuevo.addActionListener(this);
        miLimpiar.addActionListener(this);
        miExportar.addActionListener(this);
        miSalir.addActionListener(this);
        menuArchivo.add(miNuevo);
        menuArchivo.add(miLimpiar);
        menuArchivo.add(miExportar);
        menuArchivo.addSeparator();
        menuArchivo.add(miSalir);
        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 100, 25);
        add(lblNombre);
        tfNombre = new JTextField();
        tfNombre.setBounds(120, 20, 180, 25);
        add(tfNombre);
        lblMatricula = new JLabel("Matricula:");
        lblMatricula.setBounds(20, 55, 100, 25);
        add(lblMatricula);
        tfMatricula = new JTextField();
        tfMatricula.setBounds(120, 55, 180, 25);
        add(tfMatricula);
        lblPromedio = new JLabel("Promedio:");
        lblPromedio.setBounds(20, 90, 100, 25);
        add(lblPromedio);
        tfPromedio = new JTextField();
        tfPromedio.setBounds(120, 90, 180, 25);
        add(tfPromedio);
        lblCarrera = new JLabel("Carrera:");
        lblCarrera.setBounds(20, 125, 100, 25);
        add(lblCarrera);
        cmbCarrera = new JComboBox<>(new String[]{
                "Ingenieria Sistemas",
                "Administracion",
                "Contabilidad",
                "Derecho",
                "Medicina"
        });
        cmbCarrera.setBounds(120, 125, 180, 25);
        add(cmbCarrera);
        lblTurno = new JLabel("Turno:");
        lblTurno.setBounds(20, 160, 100, 25);
        add(lblTurno);
        rbMatutino = new JRadioButton("Matutino");
        rbVespertino = new JRadioButton("Vespertino");
        rbNocturno = new JRadioButton("Nocturno");
        rbMatutino.setBounds(120, 160, 100, 25);
        rbVespertino.setBounds(220, 160, 100, 25);
        rbNocturno.setBounds(320, 160, 100, 25);
        bgTurno = new ButtonGroup();
        bgTurno.add(rbMatutino);
        bgTurno.add(rbVespertino);
        bgTurno.add(rbNocturno);
        rbMatutino.setSelected(true);
        add(rbMatutino);
        add(rbVespertino);
        add(rbNocturno);
        lblServicios = new JLabel("Servicios:");
        lblServicios.setBounds(20, 195, 100, 25);
        add(lblServicios);
        chkBiblioteca = new JCheckBox("Biblioteca");
        chkDeportes = new JCheckBox("Deportes");
        chkCafeteria = new JCheckBox("Cafeteria");
        chkBiblioteca.setBounds(120, 195, 100, 25);
        chkDeportes.setBounds(220, 195, 100, 25);
        chkCafeteria.setBounds(320, 195, 100, 25);
        add(chkBiblioteca);
        add(chkDeportes);
        add(chkCafeteria);
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(20, 235, 120, 35);
        btnRegistrar.addActionListener(this);
        add(btnRegistrar);
        areaRegistros = new JTextArea();
        scroll = new JScrollPane(areaRegistros);
        scroll.setBounds(20, 285, 540, 180);
        add(scroll);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == btnRegistrar) {
            String nombre = tfNombre.getText().trim();
            String matricula = tfMatricula.getText().trim();
            String promedioTexto = tfPromedio.getText().trim();
            if (nombre.isEmpty() || matricula.isEmpty() || promedioTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Completa todos los campos");
                return;
            }
            double promedio;
            try {
                promedio = Double.parseDouble(promedioTexto);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Promedio invalido");
                return;
            }
            String carrera = cmbCarrera.getSelectedItem().toString();
            String turno = "";
            if (rbMatutino.isSelected()) turno = "Matutino";
            else if (rbVespertino.isSelected()) turno = "Vespertino";
            else if (rbNocturno.isSelected()) turno = "Nocturno";
            String servicios = "";
            if (chkBiblioteca.isSelected()) servicios += "Biblioteca ";
            if (chkDeportes.isSelected()) servicios += "Deportes ";
            if (chkCafeteria.isSelected()) servicios += "Cafeteria ";
            if (servicios.isEmpty()) servicios = "Ninguno";
            String registro =
                    "Nombre: " + nombre +
                    "\nMatricula: " + matricula +
                    "\nPromedio: " + promedio +
                    "\nCarrera: " + carrera +
                    "\nTurno: " + turno +
                    "\nServicios: " + servicios +
                    "\n-----------------------------\n";
            areaRegistros.append(registro);
            JOptionPane.showMessageDialog(this,
                    "Registro completado");
        }
        else if (src == miNuevo) {
            tfNombre.setText("");
            tfMatricula.setText("");
            tfPromedio.setText("");
            cmbCarrera.setSelectedIndex(0);
            rbMatutino.setSelected(true);
            chkBiblioteca.setSelected(false);
            chkDeportes.setSelected(false);
            chkCafeteria.setSelected(false);
        }
        else if (src == miLimpiar) {
            areaRegistros.setText("");
        }
        else if (src == miExportar) {
            JOptionPane.showMessageDialog(this,
                    "Exportacion simulada correctamente");
        }
        else if (src == miSalir) {
            int opcion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Deseas salir?",
                    "Confirmacion",
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }
    public static void main(String[] args) {
        RegistroEstudiantes ventana = new RegistroEstudiantes();
        ventana.setBounds(200, 100, 600, 550);
        ventana.setVisible(true);
    }
}