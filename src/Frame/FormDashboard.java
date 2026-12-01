package Frame;

import CRUD.loginCrud;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class FormDashboard extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormDashboard.class.getName());

    private loginCrud crud = new loginCrud();
    private String kategoriAktif = "";
    private int idAktif = -1;
    private javax.swing.Timer timerStatus;
    private FormLogin panelLogin;
    private MenuAdmin panelAdmin;

    public FormDashboard() {
        initComponents();

        panelLogin = new FormLogin(this, crud);
        JPanel bungkusLogin = new JPanel(new java.awt.GridBagLayout());
        bungkusLogin.add(panelLogin);
        panelUtama.add(bungkusLogin, "login");

        panelAdmin = new MenuAdmin(this, crud);
        panelUtama.add(panelAdmin, "admin");

        panelUtama.setPreferredSize(null);
        pack();
        this.setLocationRelativeTo(null);

        tblKomentar.setDefaultEditor(Object.class, null);
        tblKomentar.setRowHeight(26);
        for (JScrollPane sp : new JScrollPane[]{scrollDestinasi, scrollAkomodasi, scrollKuliner, scrollSeni}) {
            sp.getVerticalScrollBar().setUnitIncrement(16);
        }
        timerStatus = new javax.swing.Timer(3000, e -> lblStatus.setText(""));
        timerStatus.setRepeats(false);

        tampilSemua();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                crud.tutupKoneksi();
            }
        });
    }

    private void tampilkanKartu(String namaKartu) {
        CardLayout kartu = (CardLayout) panelUtama.getLayout();
        kartu.show(panelUtama, namaKartu);
    }

    public void tampilkanPublik() {
        getRootPane().setDefaultButton(null);
        panelAtas.setVisible(true);
        setTitle("Info Pariwisata");
        tampilSemua();
        tampilkanKartu("daftar");
    }

    public void tampilkanLogin() {
        panelAtas.setVisible(false);
        setTitle("Login Admin");
        tampilkanKartu("login");
        panelLogin.siapkan();
    }

    public void masukAdmin(String username) {
        getRootPane().setDefaultButton(null);
        panelAtas.setVisible(false);
        setTitle("Menu Admin - Info Pariwisata");
        panelAdmin.setUsername(username);
        panelAdmin.bukaAwal();
        tampilkanKartu("admin");
    }

    public void keluarAdmin() {
        tampilkanPublik();
    }

    private void tampilSemua() {
        isiKartu(wadahDestinasi, "destinasi", crud.tampilTb_destinasi());
        isiKartu(wadahAkomodasi, "akomodasi", crud.tampilTb_akomodasi());
        isiKartu(wadahKuliner, "kuliner", crud.tampilTb_kuliner());
        isiKartu(wadahSeni, "seni", crud.tampilTb_senibudaya());
    }

    private void isiKartu(JPanel wadah, String kategori, DefaultTableModel model) {
        wadah.removeAll();
        if (model.getRowCount() == 0) {
            wadah.add(new JLabel("Belum ada data di kategori ini."), BorderLayout.NORTH);
        } else {
            JPanel grid = new JPanel(new GridLayout(0, 2, 12, 12));
            grid.setOpaque(false);
            for (int i = 0; i < model.getRowCount(); i++) {
                final int baris = i;
                grid.add(new KartuData(
                        namaData(kategori, model, baris),
                        keteranganData(kategori, model, baris),
                        nilai(model, baris, "Artikel"),
                        nilai(model, baris, "Gambar"),
                        () -> bukaDetail(kategori, model, baris)));
            }
            wadah.add(grid, BorderLayout.NORTH);
        }
        wadah.revalidate();
        wadah.repaint();
    }

    private String namaData(String kategori, DefaultTableModel model, int baris) {
        return kategori.equals("destinasi") ? nilai(model, baris, "Judul") : nilai(model, baris, "Nama");
    }

    private String keteranganData(String kategori, DefaultTableModel model, int baris) {
        String tempat = kategori.equals("kuliner") ? nilai(model, baris, "Letak") : nilai(model, baris, "Lokasi");
        return tempat.isEmpty() ? "" : "Lokasi: " + tempat;
    }

    private void sembunyikanKolom(JTable tabel, String... namaKolom) {
        for (String nama : namaKolom) {
            try {
                tabel.removeColumn(tabel.getColumn(nama));
            } catch (IllegalArgumentException e) {
                // kolom tidak ada di tabel ini
            }
        }
    }

    private String nilai(DefaultTableModel model, int baris, String kolom) {
        int k = model.findColumn(kolom);
        if (k == -1) {
            return "";
        }
        Object isi = model.getValueAt(baris, k);
        return isi == null ? "" : isi.toString();
    }

    private void bukaDetail(String kategori, DefaultTableModel model, int baris) {
        kategoriAktif = kategori;
        idAktif = Integer.parseInt(nilai(model, baris, "ID"));

        String keterangan = keteranganData(kategori, model, baris);
        lblNamaDetail.setText(namaData(kategori, model, baris));
        lblLokasiDetail.setText(keterangan.isEmpty() ? " " : keterangan);
        txtArtikel.setText(nilai(model, baris, "Artikel"));
        txtArtikel.setCaretPosition(0);
        tampilFoto(nilai(model, baris, "Gambar"));
        tampilKomentar();

        txtNamaKomentar.setText("");
        txtIsiKomentar.setText("");
        lblStatus.setText("");

        tampilkanKartu("detail");
    }

    private void tampilKomentar() {
        switch (kategoriAktif) {
            case "destinasi":
                tblKomentar.setModel(crud.tampilTb_kom_desti(idAktif));
                break;
            case "akomodasi":
                tblKomentar.setModel(crud.tampilTb_kom_akomodasi(idAktif));
                break;
            case "kuliner":
                tblKomentar.setModel(crud.tampilTb_kom_kuliner(idAktif));
                break;
            case "seni":
                tblKomentar.setModel(crud.tampilTb_kom_seni(idAktif));
                break;
        }
        sembunyikanKolom(tblKomentar, "ID");
        tblKomentar.getColumn("Nama").setPreferredWidth(110);
        tblKomentar.getColumn("Komentar").setPreferredWidth(360);
        tblKomentar.getColumn("Tanggal").setPreferredWidth(90);
        lblKomentarJudul.setText("Komentar pengunjung (" + tblKomentar.getRowCount() + ")");
    }

    private boolean simpanKomentar(String nama, String isi) {
        switch (kategoriAktif) {
            case "destinasi":
                return crud.SimpanTb_kom_desti(idAktif, nama, isi);
            case "akomodasi":
                return crud.SimpanTb_kom_akomodasi(idAktif, nama, isi);
            case "kuliner":
                return crud.SimpanTb_kom_kuliner(idAktif, nama, isi);
            case "seni":
                return crud.SimpanTb_kom_seni(idAktif, nama, isi);
        }
        return false;
    }

    private void tampilFoto(String namaFile) {
        ImageIcon ikon = KartuData.muatGambar(namaFile, 300, 200);
        lblFoto.setIcon(ikon);
        lblFoto.setText(ikon == null ? "Tidak ada gambar" : "");
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelAtas = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        btnHubungi = new javax.swing.JButton();
        btnLoginAdmin = new javax.swing.JButton();
        panelUtama = new javax.swing.JPanel();
        panelDaftar = new javax.swing.JPanel();
        tabKategori = new javax.swing.JTabbedPane();
        scrollDestinasi = new javax.swing.JScrollPane();
        wadahDestinasi = new javax.swing.JPanel();
        scrollAkomodasi = new javax.swing.JScrollPane();
        wadahAkomodasi = new javax.swing.JPanel();
        scrollKuliner = new javax.swing.JScrollPane();
        wadahKuliner = new javax.swing.JPanel();
        scrollSeni = new javax.swing.JScrollPane();
        wadahSeni = new javax.swing.JPanel();
        lblPetunjuk = new javax.swing.JLabel();
        panelDetail = new javax.swing.JPanel();
        btnKembali = new javax.swing.JButton();
        lblFoto = new javax.swing.JLabel();
        lblNamaDetail = new javax.swing.JLabel();
        lblLokasiDetail = new javax.swing.JLabel();
        scrollArtikel = new javax.swing.JScrollPane();
        txtArtikel = new javax.swing.JTextArea();
        lblKomentarJudul = new javax.swing.JLabel();
        scrollKomentar = new javax.swing.JScrollPane();
        tblKomentar = new javax.swing.JTable();
        lblTulis = new javax.swing.JLabel();
        lblNamaKom = new javax.swing.JLabel();
        txtNamaKomentar = new javax.swing.JTextField();
        lblIsiKom = new javax.swing.JLabel();
        scrollIsi = new javax.swing.JScrollPane();
        txtIsiKomentar = new javax.swing.JTextArea();
        btnKirim = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Info Pariwisata");

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblJudul.setText("Info Pariwisata");

        btnHubungi.setText("Hubungi kami");
        btnHubungi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHubungiActionPerformed(evt);
            }
        });

        btnLoginAdmin.setText("Login Admin");
        btnLoginAdmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginAdminActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelAtasLayout = new javax.swing.GroupLayout(panelAtas);
        panelAtas.setLayout(panelAtasLayout);
        panelAtasLayout.setHorizontalGroup(
            panelAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAtasLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnHubungi)
                .addGap(8, 8, 8)
                .addComponent(btnLoginAdmin)
                .addGap(16, 16, 16))
        );
        panelAtasLayout.setVerticalGroup(
            panelAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAtasLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudul)
                    .addComponent(btnHubungi)
                    .addComponent(btnLoginAdmin))
                .addGap(8, 8, 8))
        );

        getContentPane().add(panelAtas, java.awt.BorderLayout.PAGE_START);

        panelUtama.setPreferredSize(new java.awt.Dimension(960, 560));
        panelUtama.setLayout(new java.awt.CardLayout());

        panelDaftar.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 12, 16));
        panelDaftar.setLayout(new java.awt.BorderLayout(0, 6));

        wadahDestinasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        wadahDestinasi.setLayout(new java.awt.BorderLayout());
        scrollDestinasi.setViewportView(wadahDestinasi);

        tabKategori.addTab("Destinasi", scrollDestinasi);

        wadahAkomodasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        wadahAkomodasi.setLayout(new java.awt.BorderLayout());
        scrollAkomodasi.setViewportView(wadahAkomodasi);

        tabKategori.addTab("Akomodasi", scrollAkomodasi);

        wadahKuliner.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        wadahKuliner.setLayout(new java.awt.BorderLayout());
        scrollKuliner.setViewportView(wadahKuliner);

        tabKategori.addTab("Kuliner", scrollKuliner);

        wadahSeni.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        wadahSeni.setLayout(new java.awt.BorderLayout());
        scrollSeni.setViewportView(wadahSeni);

        tabKategori.addTab("Seni Budaya", scrollSeni);

        panelDaftar.add(tabKategori, java.awt.BorderLayout.CENTER);

        lblPetunjuk.setText("Klik salah satu kartu untuk melihat detail dan komentar.");
        panelDaftar.add(lblPetunjuk, java.awt.BorderLayout.PAGE_END);

        panelUtama.add(panelDaftar, "daftar");

        btnKembali.setText("< Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        lblFoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFoto.setText("Tidak ada gambar");
        lblFoto.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblNamaDetail.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblNamaDetail.setText("Nama");

        lblLokasiDetail.setText("Lokasi");

        txtArtikel.setEditable(false);
        txtArtikel.setColumns(20);
        txtArtikel.setLineWrap(true);
        txtArtikel.setRows(5);
        txtArtikel.setWrapStyleWord(true);
        scrollArtikel.setViewportView(txtArtikel);

        lblKomentarJudul.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblKomentarJudul.setText("Komentar pengunjung");

        scrollKomentar.setViewportView(tblKomentar);

        lblTulis.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblTulis.setText("Tulis komentar");

        lblNamaKom.setText("Nama");

        lblIsiKom.setText("Komentar");

        txtIsiKomentar.setColumns(20);
        txtIsiKomentar.setLineWrap(true);
        txtIsiKomentar.setRows(3);
        txtIsiKomentar.setWrapStyleWord(true);
        scrollIsi.setViewportView(txtIsiKomentar);

        btnKirim.setText("Kirim");
        btnKirim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKirimActionPerformed(evt);
            }
        });

        lblStatus.setForeground(new java.awt.Color(46, 125, 50));

        javax.swing.GroupLayout panelDetailLayout = new javax.swing.GroupLayout(panelDetail);
        panelDetail.setLayout(panelDetailLayout);
        panelDetailLayout.setHorizontalGroup(
            panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDetailLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnKembali)
                    .addGroup(panelDetailLayout.createSequentialGroup()
                        .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNamaDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblLokasiDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(scrollArtikel, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKomentarJudul)
                            .addComponent(scrollKomentar, javax.swing.GroupLayout.DEFAULT_SIZE, 580, Short.MAX_VALUE)
                            .addComponent(lblTulis)
                            .addGroup(panelDetailLayout.createSequentialGroup()
                                .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNamaKom)
                                    .addComponent(lblIsiKom))
                                .addGap(12, 12, 12)
                                .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNamaKomentar)
                                    .addComponent(scrollIsi)
                                    .addGroup(panelDetailLayout.createSequentialGroup()
                                        .addComponent(btnKirim)
                                        .addGap(12, 12, 12)
                                        .addComponent(lblStatus)))))))
                .addGap(16, 16, 16))
        );
        panelDetailLayout.setVerticalGroup(
            panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDetailLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(btnKembali)
                .addGap(12, 12, 12)
                .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDetailLayout.createSequentialGroup()
                        .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lblNamaDetail)
                        .addGap(4, 4, 4)
                        .addComponent(lblLokasiDetail)
                        .addGap(10, 10, 10)
                        .addComponent(scrollArtikel, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                    .addGroup(panelDetailLayout.createSequentialGroup()
                        .addComponent(lblKomentarJudul)
                        .addGap(6, 6, 6)
                        .addComponent(scrollKomentar, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                        .addGap(12, 12, 12)
                        .addComponent(lblTulis)
                        .addGap(6, 6, 6)
                        .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNamaKom)
                            .addComponent(txtNamaKomentar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8, 8, 8)
                        .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIsiKom)
                            .addComponent(scrollIsi, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8, 8, 8)
                        .addGroup(panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnKirim)
                            .addComponent(lblStatus))))
                .addGap(16, 16, 16))
        );

        panelUtama.add(panelDetail, "detail");

        getContentPane().add(panelUtama, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        tampilkanKartu("daftar");
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnKirimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKirimActionPerformed
        String nama = txtNamaKomentar.getText().trim();
        String isi = txtIsiKomentar.getText().trim();

        if (nama.isEmpty() || isi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan komentar wajib diisi");
            return;
        }
        if (nama.length() > 50) {
            JOptionPane.showMessageDialog(this, "Nama maksimal 50 huruf");
            txtNamaKomentar.requestFocus();
            return;
        }

        if (simpanKomentar(nama, isi)) {
            txtNamaKomentar.setText("");
            txtIsiKomentar.setText("");
            tampilKomentar();
            tampilStatus("Komentar terkirim, terima kasih!");
        }
    }//GEN-LAST:event_btnKirimActionPerformed

    private void btnHubungiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHubungiActionPerformed
        javax.swing.JTextField isianEmail = new javax.swing.JTextField(25);
        javax.swing.JTextArea isianPesan = new javax.swing.JTextArea(5, 25);
        isianPesan.setLineWrap(true);
        isianPesan.setWrapStyleWord(true);

        javax.swing.JPanel isi = new javax.swing.JPanel(new java.awt.BorderLayout(0, 6));
        javax.swing.JPanel bagianEmail = new javax.swing.JPanel(new java.awt.BorderLayout(0, 2));
        bagianEmail.add(new javax.swing.JLabel("Email"), java.awt.BorderLayout.NORTH);
        bagianEmail.add(isianEmail, java.awt.BorderLayout.CENTER);
        javax.swing.JPanel bagianPesan = new javax.swing.JPanel(new java.awt.BorderLayout(0, 2));
        bagianPesan.add(new javax.swing.JLabel("Pesan"), java.awt.BorderLayout.NORTH);
        bagianPesan.add(new javax.swing.JScrollPane(isianPesan), java.awt.BorderLayout.CENTER);
        isi.add(bagianEmail, java.awt.BorderLayout.NORTH);
        isi.add(bagianPesan, java.awt.BorderLayout.CENTER);

        int pilihan = JOptionPane.showConfirmDialog(this, isi, "Hubungi kami",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (pilihan != JOptionPane.OK_OPTION) {
            return;
        }

        String email = isianEmail.getText().trim();
        String pesan = isianPesan.getText().trim();
        if (email.isEmpty() || pesan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email dan pesan wajib diisi");
            return;
        }
        if (crud.SimpanMassages(email, pesan)) {
            JOptionPane.showMessageDialog(this, "Pesan terkirim, terima kasih!");
        }
    }//GEN-LAST:event_btnHubungiActionPerformed

    private void btnLoginAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginAdminActionPerformed
        tampilkanLogin();
    }//GEN-LAST:event_btnLoginAdminActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new FormDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHubungi;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnKirim;
    private javax.swing.JButton btnLoginAdmin;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JLabel lblIsiKom;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKomentarJudul;
    private javax.swing.JLabel lblLokasiDetail;
    private javax.swing.JLabel lblNamaDetail;
    private javax.swing.JLabel lblNamaKom;
    private javax.swing.JLabel lblPetunjuk;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTulis;
    private javax.swing.JPanel panelAtas;
    private javax.swing.JPanel panelDaftar;
    private javax.swing.JPanel panelDetail;
    private javax.swing.JPanel panelUtama;
    private javax.swing.JScrollPane scrollAkomodasi;
    private javax.swing.JScrollPane scrollArtikel;
    private javax.swing.JScrollPane scrollDestinasi;
    private javax.swing.JScrollPane scrollIsi;
    private javax.swing.JScrollPane scrollKomentar;
    private javax.swing.JScrollPane scrollKuliner;
    private javax.swing.JScrollPane scrollSeni;
    private javax.swing.JTabbedPane tabKategori;
    private javax.swing.JTable tblKomentar;
    private javax.swing.JTextArea txtArtikel;
    private javax.swing.JTextArea txtIsiKomentar;
    private javax.swing.JTextField txtNamaKomentar;
    private javax.swing.JPanel wadahAkomodasi;
    private javax.swing.JPanel wadahDestinasi;
    private javax.swing.JPanel wadahKuliner;
    private javax.swing.JPanel wadahSeni;
    // End of variables declaration//GEN-END:variables
}
