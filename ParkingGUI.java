import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ParkingGUI extends JFrame {

    JTextField txtPlat, txtJam;
    JComboBox<String> cmbLevel;
    JButton btnHitung;
    JLabel lblHasil;
    JTextArea txtStruk;

    public ParkingGUI() {
        setTitle("Smart Parking System");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(230, 230, 230));

        // ===== JUDUL =====
        JLabel lblTitle = new JLabel("SMART PARKING SYSTEM", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(lblTitle, BorderLayout.NORTH);

        // ===== PANEL FORM =====
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nomor Plat"), gbc);

        txtPlat = new JTextField();
        txtPlat.setFont(font);
        gbc.gridx = 1;
        panel.add(txtPlat, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Lama Parkir (Jam)"), gbc);

        txtJam = new JTextField();
        txtJam.setFont(font);
        gbc.gridx = 1;
        panel.add(txtJam, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Jenis Kendaraan"), gbc);

        cmbLevel = new JComboBox<>(new String[]{"Mobil", "Motor", "VIP"});
        cmbLevel.setFont(font);
        gbc.gridx = 1;
        panel.add(cmbLevel, gbc);

        btnHitung = new JButton("Cetak Struk");
        btnHitung.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnHitung.setBackground(new Color(46, 204, 113));
        btnHitung.setForeground(Color.WHITE);
        btnHitung.setFocusPainted(false);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        panel.add(btnHitung, gbc);

        add(panel, BorderLayout.CENTER);

        // ===== PANEL STRUK =====
        txtStruk = new JTextArea();
        txtStruk.setEditable(false);
        txtStruk.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtStruk.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(txtStruk);
        scroll.setBorder(BorderFactory.createTitledBorder("Struk Parkir"));
        scroll.setPreferredSize(new Dimension(450, 200));

        add(scroll, BorderLayout.SOUTH);

        // EVENT
        btnHitung.addActionListener(e -> hitungParkir());
    }

    void hitungParkir() {
        try {
            String plat = txtPlat.getText();
            int jam = Integer.parseInt(txtJam.getText());
            String level = cmbLevel.getSelectedItem().toString();

            Kendaraan kendaraan;

            if (level.equals("VIP")) {
                kendaraan = new VIP(plat, jam);
            } else if (level.equals("Mobil")) {
                kendaraan = new Mobil(plat, jam);
            } else {
                kendaraan = new Motor(plat, jam);
            }

            int biaya = kendaraan.hitungBiaya();

            // FORMAT STRUK
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

            txtStruk.setText(
                    "==============================\n" +
                            "        STRUK PARKIR          \n" +
                            "==============================\n" +
                            "Waktu      : " + LocalDateTime.now().format(formatter) + "\n" +
                            "Nomor Plat : " + plat + "\n" +
                            "Jenis      : " + kendaraan.getLevel() + "\n" +
                            "Lama Parkir: " + jam + " jam\n" +
                            "------------------------------\n" +
                            "Total Bayar: Rp " + biaya + "\n" +
                            "==============================\n" +
                            " Terima Kasih 🚗              \n"
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Input tidak valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new ParkingGUI().setVisible(true);
    }
}
