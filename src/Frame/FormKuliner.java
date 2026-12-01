package Frame;

import CRUD.loginCrud;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class FormKuliner extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormKuliner.class.getName());

    private loginCrud crud;
    private javax.swing.Timer timerStatus;

    public FormKuliner(loginCrud crud) {
        this.crud = crud;
        initComponents();
        tblKuliner.setDefaultEditor(Object.class, null);

        timerStatus = new javax.swing.Timer(3000, e -> lblStatus.setText(""));
        timerStatus.setRepeats(false);
        tampilData();
    }

    public void muatUlang() {
        tampilData();
        bersihForm();
    }

    private void tampilData() {
        tblKuliner.setModel(crud.tampilTb_kuliner());
    }

    private void bersihForm() {
        txtId.setText("");
        txtNama.setText("");
        txtLetak.setText("");
        txtGambar.setText("");
        txtArtikel.setText("");
        lblFoto.setIcon(null);
        tblKuliner.clearSelection();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    private boolean isianKosong() {
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama wajib diisi");
            txtNama.requestFocus();
            return true;
        }
        return false;
    }

    private boolean belumPilihData() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data di tabel");
            return true;
        }
        return false;
    }

    private String ambil(javax.swing.JTable tabel, int baris, String kolom) {
        DefaultTableModel model = (DefaultTableModel) tabel.getModel();
        int k = model.findColumn(kolom);
        if (k == -1) {
            return "";
        }
        Object isi = model.getValueAt(tabel.convertRowIndexToModel(baris), k);
        return isi == null ? "" : isi.toString();
    }

    private void tampilFoto(String namaFile) {
        lblFoto.setIcon(KartuData.muatGambar(namaFile, lblFoto.getWidth(), lblFoto.getHeight()));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        jLabelInfo = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblLetak = new javax.swing.JLabel();
        txtLetak = new javax.swing.JTextField();
        lblGambar = new javax.swing.JLabel();
        txtGambar = new javax.swing.JTextField();
        btnPilihGambar = new javax.swing.JButton();
        lblArtikel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtArtikel = new javax.swing.JTextArea();
        lblFoto = new javax.swing.JLabel();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblKuliner = new javax.swing.JTable();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabelJudul.setText("Data Kuliner");

        jLabelInfo.setText("Isi form lalu tekan Simpan untuk data baru. Klik baris tabel untuk mengubah atau menghapus.");

        lblId.setText("ID");

        txtId.setEditable(false);

        lblNama.setText("Nama");

        lblLetak.setText("Letak");

        lblGambar.setText("Gambar");

        txtGambar.setEditable(false);

        btnPilihGambar.setText("Pilih...");
        btnPilihGambar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPilihGambarActionPerformed(evt);
            }
        });

        lblArtikel.setText("Artikel");

        txtArtikel.setColumns(20);
        txtArtikel.setLineWrap(true);
        txtArtikel.setRows(5);
        txtArtikel.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtArtikel);

        lblFoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFoto.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnBersih.setText("Bersih");
        btnBersih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihActionPerformed(evt);
            }
        });

        lblStatus.setForeground(new java.awt.Color(46, 125, 50));

        tblKuliner.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKulinerMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblKuliner);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabelJudul)
                        .addComponent(jLabelInfo)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblId)
                                .addComponent(lblNama)
                                .addComponent(lblLetak)
                                .addComponent(lblGambar))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtLetak, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(txtGambar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(6, 6, 6)
                                    .addComponent(btnPilihGambar, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(24, 24, 24)
                            .addComponent(lblArtikel)
                            .addGap(12, 12, 12)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(16, 16, 16)
                            .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnSimpan)
                            .addGap(8, 8, 8)
                            .addComponent(btnUbah)
                            .addGap(8, 8, 8)
                            .addComponent(btnHapus)
                            .addGap(8, 8, 8)
                            .addComponent(btnBersih)
                            .addGap(16, 16, 16)
                            .addComponent(lblStatus))
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE))
                    .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(jLabelJudul)
                    .addGap(4, 4, 4)
                    .addComponent(jLabelInfo)
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblId)
                                .addComponent(txtId))
                            .addGap(8, 8, 8)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblNama)
                                .addComponent(txtNama))
                            .addGap(8, 8, 8)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblLetak)
                                .addComponent(txtLetak))
                            .addGap(8, 8, 8)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblGambar)
                                .addComponent(txtGambar)
                                .addComponent(btnPilihGambar)))
                        .addComponent(lblArtikel)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnSimpan)
                        .addComponent(btnUbah)
                        .addComponent(btnHapus)
                        .addComponent(btnBersih)
                        .addComponent(lblStatus))
                    .addGap(16, 16, 16)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnPilihGambarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPilihGambarActionPerformed
        JFileChooser pilih = new JFileChooser();
        pilih.setFileFilter(new FileNameExtensionFilter("Gambar (jpg, png)", "jpg", "jpeg", "png"));

        if (pilih.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File asal = pilih.getSelectedFile();
            try {
                File folder = new File("gambar");
                folder.mkdirs();
                File tujuan = new File(folder, asal.getName());
                Files.copy(asal.toPath(), tujuan.toPath(), StandardCopyOption.REPLACE_EXISTING);

                txtGambar.setText(asal.getName());
                tampilFoto(asal.getName());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }//GEN-LAST:event_btnPilihGambarActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (isianKosong()) {
            return;
        }
        String judul = txtNama.getText();
        if (crud.SimpanTb_kuliner(judul, txtGambar.getText(), txtLetak.getText(), txtArtikel.getText())) {
            tampilData();
            bersihForm();
            tampilStatus("Data \"" + judul + "\" tersimpan");
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (belumPilihData() || isianKosong()) {
            return;
        }
        int id = Integer.parseInt(txtId.getText());
        String judul = txtNama.getText();
        if (crud.ubahTb_kuliner(id, judul, txtGambar.getText(), txtLetak.getText(), txtArtikel.getText())) {
            tampilData();
            bersihForm();
            tampilStatus("Data \"" + judul + "\" diubah");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (belumPilihData()) {
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin hapus \"" + txtNama.getText() + "\"?\nKomentarnya juga ikut terhapus.",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText());
            String judul = txtNama.getText();
            if (crud.hapusTb_kuliner(id)) {
                tampilData();
                bersihForm();
                tampilStatus("Data \"" + judul + "\" dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void tblKulinerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKulinerMouseClicked
        int baris = tblKuliner.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(tblKuliner, baris, "ID"));
        txtNama.setText(ambil(tblKuliner, baris, "Nama"));
        txtLetak.setText(ambil(tblKuliner, baris, "Letak"));
        txtGambar.setText(ambil(tblKuliner, baris, "Gambar"));
        txtArtikel.setText(ambil(tblKuliner, baris, "Artikel"));
        tampilFoto(txtGambar.getText());
    }//GEN-LAST:event_tblKulinerMouseClicked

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

        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes FormKuliner");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new FormKuliner(new loginCrud()));
            jendela.pack();
            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnPilihGambar;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblArtikel;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JLabel lblGambar;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblLetak;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblKuliner;
    private javax.swing.JTextArea txtArtikel;
    private javax.swing.JTextField txtGambar;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtLetak;
    private javax.swing.JTextField txtNama;
    // End of variables declaration//GEN-END:variables
}
