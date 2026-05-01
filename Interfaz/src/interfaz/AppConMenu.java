package interfaz;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.KeyStroke;
/**
 *
 * @author axelr
 * 24580026
 */
public class AppConMenu extends JFrame implements ActionListener {
 private JMenuBar menuBar;
 private JMenu menuVista, menuTamano, menuAyuda;
 private JMenu subHerramientas;
private JMenuItem miMensaje, miCambiarTexto;
 private JMenuItem miRojo, miAzul, miVerde, miBlancoFondo;
 private JMenuItem mi800,miMaximizar, mi1024, miSalir, miAcerca;
 private JLabel lblInfo;
 public AppConMenu() {
 setLayout(null);
 setTitle("Aplicacion con Menu");
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 // ---- Construccion del menu ----
 menuBar = new JMenuBar();
 setJMenuBar(menuBar);
 // Menu Vista
 menuVista = new JMenu("Vista");
 menuBar.add(menuVista);
 miRojo = new JMenuItem("Fondo Rojo");
 miAzul = new JMenuItem("Fondo Azul");
 miVerde = new JMenuItem("Fondo Verde");
 miBlancoFondo = new JMenuItem("Restaurar fondo");
 miRojo.addActionListener(this);
 miAzul.addActionListener(this);
 miVerde.addActionListener(this);
 miBlancoFondo.addActionListener(this);
 menuVista.add(miRojo);
 menuVista.add(miAzul);
 menuVista.add(miVerde);
 menuVista.addSeparator(); // Linea separadora
 menuVista.add(miBlancoFondo);
 subHerramientas = new JMenu("Herramientas");

miMensaje = new JMenuItem("Mostrar mensaje");
miCambiarTexto = new JMenuItem("Cambiar texto");

miMensaje.addActionListener(this);
miCambiarTexto.addActionListener(this);

subHerramientas.add(miMensaje);
subHerramientas.add(miCambiarTexto);

menuVista.addSeparator();
menuVista.add(subHerramientas);
 // Menu Ventana (con submenu)
 menuTamano = new JMenu("Ventana");
 menuBar.add(menuTamano);
 mi800 = new JMenuItem("800 x 600");
 mi1024 = new JMenuItem("1024 x 768");
 miMaximizar = new JMenuItem("Maximizar");
miMaximizar.addActionListener(this);
 miSalir = new JMenuItem("Salir");
 mi800.addActionListener(this);
 mi1024.addActionListener(this);
 miSalir.addActionListener(this);
 menuTamano.add(mi800);
 menuTamano.add(mi1024);
 menuTamano.add(miMaximizar);
 menuTamano.addSeparator();
 menuTamano.add(miSalir);
 // Menu Ayuda
 menuAyuda = new JMenu("Ayuda");
 menuBar.add(menuAyuda);
 miAcerca = new JMenuItem("Acerca de...");
 miAcerca.addActionListener(this);
 menuAyuda.add(miAcerca);
 // Contenido de la ventana
 lblInfo = new JLabel("Usa el menu para interactuar");
 lblInfo.setBounds(20, 20, 400, 30);
 add(lblInfo);
 miRojo.setAccelerator(KeyStroke.getKeyStroke("ctrl R"));
miAzul.setAccelerator(KeyStroke.getKeyStroke("ctrl A"));
miVerde.setAccelerator(KeyStroke.getKeyStroke("ctrl V"));
miBlancoFondo.setAccelerator(KeyStroke.getKeyStroke("ctrl B"));

mi800.setAccelerator(KeyStroke.getKeyStroke("ctrl 8"));
mi1024.setAccelerator(KeyStroke.getKeyStroke("ctrl 1"));
miMaximizar.setAccelerator(KeyStroke.getKeyStroke("ctrl M"));
miSalir.setAccelerator(KeyStroke.getKeyStroke("ctrl S"));
miAcerca.setAccelerator(KeyStroke.getKeyStroke("F1"));
 }
 @Override
 public void actionPerformed(ActionEvent e) {
 Object src = e.getSource();
 Container fondo = getContentPane();
 if (src == miRojo) fondo.setBackground(new Color(220, 80, 80));
 else if (src == miAzul) fondo.setBackground(new Color(70, 130, 200));
 else if (src == miVerde) fondo.setBackground(new Color(80, 200, 120));
 else if (src == miBlancoFondo) fondo.setBackground(null);
 else if (src == mi800) setSize(800, 600);
 else if (src == mi1024) setSize(1024, 768);
 else if (src == miSalir) {
    int opcion = JOptionPane.showConfirmDialog(
        this,
        "¿Seguro que deseas salir?",
        "Confirmar salida",
        JOptionPane.YES_NO_OPTION
    );

    if (opcion == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
}
 else if (src == miMaximizar)
    setExtendedState(JFrame.MAXIMIZED_BOTH);
 else if (src == miMensaje) {
    JOptionPane.showMessageDialog(this, "Herramienta activada");
}
else if (src == miCambiarTexto) {
    lblInfo.setText("Texto modificado desde Herramientas");
}
 else if (src == miAcerca) 
 {
 JOptionPane.showMessageDialog(this,
 "Practica de Menus con Swing\nVersion 1.0",
 "Acerca de", JOptionPane.INFORMATION_MESSAGE);
 }
 }
 public static void main(String[] args) {
 AppConMenu app = new AppConMenu();
 app.setBounds(150, 100, 600, 400);
 app.setVisible(true);
 }
}

