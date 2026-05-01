package interfaz;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.event.*;
/**
 *
 * @author axelr
 * 24580026
 */
public class EditorNotas  extends JFrame implements ActionListener {
 private JTextArea areaNota;
 private JScrollPane scroll;
 private JTextField tfBuscar;
 private JButton btnContar, btnBuscar, btnLimpiar, btnMayusculas;
 private JLabel lblEstado, lblCaracteres;
 public EditorNotas() {
 setLayout(null);
 setTitle("Editor de Notas");
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 areaNota = new JTextArea();
 areaNota.setLineWrap(true);
 areaNota.setWrapStyleWord(true);
 scroll = new JScrollPane(areaNota);
 scroll.setBounds(10, 10, 560, 280);
 add(scroll);
 areaNota.getDocument().addDocumentListener(new DocumentListener() {
    public void insertUpdate(DocumentEvent e) {
        actualizarContador();
    }

    public void removeUpdate(DocumentEvent e) {
        actualizarContador();
    }

    public void changedUpdate(DocumentEvent e) {
        actualizarContador();
    }
});
 tfBuscar = new JTextField();
 tfBuscar.setBounds(10, 310, 200, 30);
 add(tfBuscar);
 btnBuscar = new JButton("Buscar");
 btnBuscar.setBounds(220, 310, 100, 30);
 btnBuscar.addActionListener(this);
 add(btnBuscar);
 btnContar = new JButton("Contar palabras");
 btnContar.setBounds(330, 310, 140, 30);
 btnContar.addActionListener(this);
 add(btnContar);
 btnLimpiar = new JButton("Limpiar");
 btnLimpiar.setBounds(480, 310, 90, 30);
 btnLimpiar.addActionListener(this);
 add(btnLimpiar);
 btnMayusculas = new JButton("Mayúsculas");
btnMayusculas.setBounds(220, 350, 140, 30);
btnMayusculas.addActionListener(this);
add(btnMayusculas);
 lblEstado = new JLabel("Listo.");
 lblEstado.setBounds(10, 360, 560, 25);
 add(lblEstado);
 lblCaracteres = new JLabel("Caracteres: 0");
lblCaracteres.setBounds(400, 360, 170, 25);
add(lblCaracteres);
 }
 @Override
 public void actionPerformed(ActionEvent e) {
 String texto = areaNota.getText();
 if (e.getSource() == btnContar) {
 if (texto.trim().isEmpty()) {
 lblEstado.setText("El area esta vacia.");
 } else {
 String[] palabras = texto.trim().split("\\s+");
 lblEstado.setText("Total de palabras: " + palabras.length);
 }
 }
 if (e.getSource() == btnBuscar) {
 String termino = tfBuscar.getText().trim();
 if (termino.isEmpty()) {
 lblEstado.setText("Escribe algo en el campo de busqueda.");
 return;
 }
 if (texto.contains(termino)) {
 lblEstado.setText("Encontrado: '" + termino + "' en el texto.");
 } else {
 lblEstado.setText("No se encontro: '" + termino + "'");
 }
 }
 if (e.getSource() == btnLimpiar) {
 areaNota.setText("");
 tfBuscar.setText("");
 lblEstado.setText("Listo.");
 }
 if (e.getSource() == btnMayusculas) {
    if (texto.trim().isEmpty()) {
        lblEstado.setText("No hay texto para convertir.");
    } else {
        areaNota.setText(texto.toUpperCase());
        lblEstado.setText("Texto convertido a mayúsculas.");
    }
}
 }
 private void actualizarContador() {
    int cantidad = areaNota.getText().length();
    lblCaracteres.setText("Caracteres: " + cantidad);
}
 public static void main(String[] args) {
 EditorNotas editor = new EditorNotas();
 editor.setBounds(150, 100, 600, 430);
 editor.setVisible(true);
 }
}
