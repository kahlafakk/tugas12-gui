import javax.swing.*;
import java.awt.*;
 
public class BiodataMahasiswa2 extends JFrame {
 
    JTextField txtNim = new JTextField(20);
    JTextField txtNama = new JTextField(20);
    JTextField txtProdi = new JTextField(20);
    JTextArea txtOutput = new JTextArea();
 
    public BiodataMahasiswa2() {
        setTitle("Aplikasi Biodata Mahasiswa (Reset Semua)");
        setSize(500, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));
 
        // panel input
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 5, 8));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Data"));
        panelInput.add(new JLabel("NIM"));
        panelInput.add(txtNim);
        panelInput.add(new JLabel("Nama"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Program Studi"));
        panelInput.add(txtProdi);
 
        JButton btnTampilkan = new JButton("Tampilkan");
        JButton btnReset = new JButton("Reset");
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTombol.add(btnTampilkan);
        panelTombol.add(btnReset);
 
        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);
 
        // panel output
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollOutput = new JScrollPane(txtOutput);
        scrollOutput.setBorder(BorderFactory.createTitledBorder("Output"));
 
        add(panelAtas, BorderLayout.NORTH);
        add(scrollOutput, BorderLayout.CENTER);
 
        // event: tampilkan
        btnTampilkan.addActionListener(e -> txtOutput.setText(
                "========== BIODATA MAHASISWA ==========\n\n" +
                String.format("%-14s: %s%n", "NIM", txtNim.getText()) +
                String.format("%-14s: %s%n", "Nama", txtNama.getText()) +
                String.format("%-14s: %s%n", "Program Studi", txtProdi.getText())
        ));
 
        // event: reset (membersihkan input dan output)
        btnReset.addActionListener(e -> {
            txtNim.setText("");
            txtNama.setText("");
            txtProdi.setText("");
            txtOutput.setText("");
        });
    }
 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BiodataMahasiswa2().setVisible(true));
    }
}