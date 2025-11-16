package aplikasiagendapribadi;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AplikasiAgendaPribadi extends JFrame {

    // ===============================
    //        MODEL (OOP)
    // ===============================
    class Agenda {
        private String judul;
        private String tanggal;
        private String deskripsi;

        public Agenda(String judul, String tanggal, String deskripsi) {
            this.judul = judul;
            this.tanggal = tanggal;
            this.deskripsi = deskripsi;
        }

        public String getJudul() { return judul; }
        public String getTanggal() { return tanggal; }
        public String getDeskripsi() { return deskripsi; }

        public void setJudul(String judul) { this.judul = judul; }
        public void setTanggal(String tanggal) { this.tanggal = tanggal; }
        public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

        @Override
        public String toString() {
            return judul + " - " + tanggal;
        }
    }

    // ===============================
    //      CONTROLLER (OOP)
    // ===============================
    class AgendaController {
        private final ArrayList<Agenda> data = new ArrayList<>();

        public void tambah(Agenda a) { data.add(a); }
        public void hapus(int index) { data.remove(index); }
        public void update(int index, Agenda a) { data.set(index, a); }
        public ArrayList<Agenda> getAll() { return data; }
    }

    // ===============================
    //             GUI
    // ===============================
    private final AgendaController controller = new AgendaController();

    private final DefaultListModel<Agenda> model = new DefaultListModel<>();
    private final JList<Agenda> listAgenda = new JList<>(model);

    private final JTextField txtJudul = new JTextField();
    private final JTextField txtTanggal = new JTextField();
    private final JTextArea txtDeskripsi = new JTextArea();

    private final JTextArea detail = new JTextArea();

    public AplikasiAgendaPribadi() {

        setTitle("Aplikasi Agenda Pribadi");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // ======================
        //  Panel Input
        // ======================
        JPanel panelInput = new JPanel(new GridLayout(6, 1, 5, 5));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Agenda"));

        panelInput.add(new JLabel("Judul:"));
        panelInput.add(txtJudul);

        panelInput.add(new JLabel("Tanggal (dd/mm/yyyy):"));
        panelInput.add(txtTanggal);

        panelInput.add(new JLabel("Deskripsi:"));
        panelInput.add(new JScrollPane(txtDeskripsi));

        // ======================
        //  Panel Tombol
        // ======================
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");

        JPanel panelBtn = new JPanel();
        panelBtn.add(btnTambah);
        panelBtn.add(btnUbah);
        panelBtn.add(btnHapus);

        // Panel kiri = input + tombol
        JPanel kiri = new JPanel(new BorderLayout());
        kiri.add(panelInput, BorderLayout.CENTER);
        kiri.add(panelBtn, BorderLayout.SOUTH);

        add(kiri, BorderLayout.WEST);

        // ======================
        //  Panel List Agenda
        // ======================
        JPanel panelList = new JPanel(new BorderLayout());
        panelList.setBorder(BorderFactory.createTitledBorder("Daftar Agenda"));

        panelList.add(new JScrollPane(listAgenda), BorderLayout.CENTER);

        add(panelList, BorderLayout.CENTER);

        // ======================
        //  Panel Detail
        // ======================
        detail.setEditable(false);
        JPanel panelDetail = new JPanel(new BorderLayout());
        panelDetail.setBorder(BorderFactory.createTitledBorder("Detail Agenda"));
        panelDetail.add(new JScrollPane(detail), BorderLayout.CENTER);

        add(panelDetail, BorderLayout.EAST);

        // ======================
        //  EVENT HANDLER
        // ======================

        // Klik list menampilkan detail
        listAgenda.addListSelectionListener(e -> {
            Agenda a = listAgenda.getSelectedValue();
            if (a != null) {
                detail.setText(
                        "Judul : " + a.getJudul() + "\n" +
                        "Tanggal : " + a.getTanggal() + "\n\n" +
                        "Deskripsi:\n" + a.getDeskripsi()
                );
            }
        });

        // Tambah
        btnTambah.addActionListener(e -> {
            Agenda a = new Agenda(
                    txtJudul.getText(),
                    txtTanggal.getText(),
                    txtDeskripsi.getText()
            );
            controller.tambah(a);
            model.addElement(a);
            clearInput();
        });

        // Ubah
        btnUbah.addActionListener(e -> {
            int idx = listAgenda.getSelectedIndex();
            if (idx >= 0) {
                Agenda a = new Agenda(
                        txtJudul.getText(),
                        txtTanggal.getText(),
                        txtDeskripsi.getText()
                );
                controller.update(idx, a);
                model.set(idx, a);
                clearInput();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih agenda dulu!");
            }
        });

        // Hapus
        btnHapus.addActionListener(e -> {
            int idx = listAgenda.getSelectedIndex();
            if (idx >= 0) {
                controller.hapus(idx);
                model.remove(idx);
                detail.setText("");
                clearInput();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih agenda dulu!");
            }
        });
    }

    private void clearInput() {
        txtJudul.setText("");
        txtTanggal.setText("");
        txtDeskripsi.setText("");
    }

    public static void main(String[] args) {
        new AplikasiAgendaPribadi().setVisible(true);
    }
}
