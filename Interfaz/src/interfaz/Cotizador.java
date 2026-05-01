package interfaz;
import javax.swing.*;
import java.awt.event.*;
/**
 *
 * @author axelr
 * 24580026
 */
public class Cotizador extends JFrame implements ActionListener {
 // Plan base (excluyentes)
 private JLabel lblPlan, lblExtras, lblTotal;
 private JRadioButton rBasico, rProfesional, rEmpresarial;
 private ButtonGroup bgPlanes;
 // Extras (acumulables)
 private JCheckBox chkSoporte, chkBackup, chkSeguridad;
 private JButton btnCotizar, btnLimpiar;
 public Cotizador() {
 setLayout(null);
 setTitle("Cotizador de Servicios");
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 lblPlan = new JLabel("Selecciona tu plan:");
 lblPlan.setBounds(20, 15, 200, 25);
 add(lblPlan);
 bgPlanes = new ButtonGroup();
 rBasico = new JRadioButton("Basico $199/mes");
 rProfesional = new JRadioButton("Profesional $399/mes");
 rEmpresarial = new JRadioButton("Empresarial $799/mes");
 rBasico.setBounds(20, 45, 250, 25);
 rProfesional.setBounds(20, 75, 250, 25);
 rEmpresarial.setBounds(20, 105, 250, 25);
 rBasico.setSelected(true); // Valor por defecto
 bgPlanes.add(rBasico);
 bgPlanes.add(rProfesional);
 bgPlanes.add(rEmpresarial);
 add(rBasico); add(rProfesional); add(rEmpresarial);
 lblExtras = new JLabel("Servicios adicionales:");
 lblExtras.setBounds(20, 145, 220, 25);
 add(lblExtras);
 chkSoporte = new JCheckBox("Soporte 24/7 +$99");
 chkBackup = new JCheckBox("Backup diario +$49");
 chkSeguridad = new JCheckBox("Seguridad Plus +$79");
 chkSoporte.setBounds(20, 175, 250, 25);
 chkBackup.setBounds(20, 205, 250, 25);
 chkSeguridad.setBounds(20, 235, 250, 25);
 add(chkSoporte); add(chkBackup); add(chkSeguridad);
 btnCotizar = new JButton("Ver cotizacion");
 btnCotizar.setBounds(20, 280, 160, 35);
 btnCotizar.addActionListener(this);
 add(btnCotizar);
 btnLimpiar = new JButton("Limpiar");
btnLimpiar.setBounds(190, 280, 130, 35);
btnLimpiar.addActionListener(this);
add(btnLimpiar);
 lblTotal = new JLabel("Total mensual: $0.00");
 lblTotal.setBounds(20, 330, 300, 30);
 add(lblTotal);
 }
 @Override
 public void actionPerformed(ActionEvent e) {
 int total = 0;
 // Plan base
 if (rBasico.isSelected()) total += 199;
 else if (rProfesional.isSelected()) total += 399;
 else if (rEmpresarial.isSelected()) total += 799;
 // Extras seleccionados
 if (chkSoporte.isSelected()) total += 99;
 if (chkBackup.isSelected()) total += 49;
 if (chkSeguridad.isSelected()) total += 79;
 lblTotal.setText(String.format("Total mensual: $%,d MXN", total));
 String resumen = "Resumen de cotizacion\n\n";

if (rBasico.isSelected()) resumen += "Basico: $199\n";
else if (rProfesional.isSelected()) resumen += "Profesional: $399\n";
else if (rEmpresarial.isSelected()) resumen += "Empresarial: $799\n";

if (chkSoporte.isSelected()) resumen += "Soporte 24/7: $99\n";
if (chkBackup.isSelected()) resumen += "Backup diario: $49\n";
if (chkSeguridad.isSelected()) resumen += "Seguridad Plus: $79\n";

resumen += "\nTotal mensual: $" + total + " MXN";

JOptionPane.showMessageDialog(
    this,
    resumen,
    "Detalle de Cotizacion",
    JOptionPane.INFORMATION_MESSAGE
);
 if (e.getSource() == btnLimpiar) {
    rBasico.setSelected(true);

    chkSoporte.setSelected(false);
    chkBackup.setSelected(false);
    chkSeguridad.setSelected(false);

    lblTotal.setText("Total mensual: $0.00");
    return;
}
 }
 public static void main(String[] args) {
 Cotizador cot = new Cotizador();
 cot.setBounds(200, 150, 340, 420);
 cot.setVisible(true);
 }
}
