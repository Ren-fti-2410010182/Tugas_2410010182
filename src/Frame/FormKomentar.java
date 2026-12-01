package Frame;

import CRUD.loginCrud;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormKomentar extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormKomentar.class.getName());

    private loginCrud crud;
    private javax.swing.Timer timerStatus;
    private boolean sedangIsi = false;

    public FormKomentar(loginCrud crud) {
        this.crud = crud;
        initComponents();
        tblKomentar.setDefaultEditor(Object.class, null);
        tblKomentar.setRowHeight(24);

        timerStatus = new javax.swing.Timer(3000, e -> lblStatus.setText(""));
        timerStatus.setRepeats(false);
        sedangIsi = true;
        cmbKategori.setModel(new DefaultComboBoxModel<>(new String[]{"Destinasi", "Akomodasi", "Kuliner", "Seni Budaya"}));
        sedangIsi = false;
        isiDaftarData();
    }

    public void muatUlang() {
        isiDaftarData();
    }

    private void isiDaftarData() {
        sedangIsi = true;
        DefaultTableModel sumber;
        String kolomNama = "Nama";
        switch (cmbKategori.getSelectedIndex()) {
            case 0:
                sumber = crud.tampilTb_destinasi();
                kolomNama = "Judul";
                break;
            case 1:
                sumber = crud.tampilTb_akomodasi();
                break;
            case 2:
                sumber = crud.tampilTb_kuliner();
                break;
            default:
                sumber = crud.tampilTb_senibudaya();
        }
        DefaultComboBoxModel<String> isi = new DefaultComboBoxModel<>();
        int kId = sumber.findColumn("ID");
        int kNama = sumber.findColumn(kolomNama);
        for (int i = 0; i < sumber.getRowCount(); i++) {
            isi.addElement(sumber.getValueAt(i, kId) + " - " + sumber.getValueAt(i, kNama));
        }
        cmbData.setModel(isi);
        sedangIsi = false;
        tampilKomentar();
    }

    private int idDataTerpilih() {
        Object pilihan = cmbData.getSelectedItem();
        if (pilihan == null) {
            return -1;
        }
        String teks = pilihan.toString();
        return Integer.parseInt(teks.substring(0, teks.indexOf(" - ")));
    }

    private void tampilKomentar() {
        int id = idDataTerpilih();
        if (id == -1) {
            tblKomentar.setModel(new DefaultTableModel(new Object[]{"Nama", "Komentar", "Tanggal"}, 0));
            return;
        }
        switch (cmbKategori.getSelectedIndex()) {
            case 0:
                tblKomentar.setModel(crud.tampilTb_kom_desti(id));
                break;
            case 1:
                tblKomentar.setModel(crud.tampilTb_kom_akomodasi(id));
                break;
            case 2:
                tblKomentar.setModel(crud.tampilTb_kom_kuliner(id));
                break;
            default:
                tblKomentar.setModel(crud.tampilTb_kom_seni(id));
        }
        sembunyikanKolom(tblKomentar, "ID");
        tblKomentar.getColumn("Nama").setPreferredWidth(120);
        tblKomentar.getColumn("Komentar").setPreferredWidth(420);
        tblKomentar.getColumn("Tanggal").setPreferredWidth(90);
    }

    private boolean hapusKomentar(int idKomentar) {
        switch (cmbKategori.getSelectedIndex()) {
            case 0:
                return crud.hapusTb_kom_desti(idKomentar);
            case 1:
                return crud.hapusTb_kom_akomodasi(idKomentar);
            case 2:
                return crud.hapusTb_kom_kuliner(idKomentar);
            default:
                return crud.hapusTb_kom_seni(idKomentar);
        }
    }

    private void sembunyikanKolom(javax.swing.JTable tabel, String... namaKolom) {
        for (String nama : namaKolom) {
            try {
                tabel.removeColumn(tabel.getColumn(nama));
            } catch (IllegalArgumentException e) {
                // kolom tidak ada di tabel ini
            }
        }
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        jLabelInfo = new javax.swing.JLabel();
        lblKategori = new javax.swing.JLabel();
        cmbKategori = new javax.swing.JComboBox<>();
        lblData = new javax.swing.JLabel();
        cmbData = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKomentar = new javax.swing.JTable();
        btnHapus = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabelJudul.setText("Moderasi Komentar");

        jLabelInfo.setText("Pilih kategori dan data, lalu hapus komentar yang tidak pantas.");

        lblKategori.setText("Kategori");

        cmbKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbKategoriActionPerformed(evt);
            }
        });

        lblData.setText("Data");

        cmbData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDataActionPerformed(evt);
            }
        });

        jScrollPane1.setViewportView(tblKomentar);

        btnHapus.setText("Hapus komentar");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        lblStatus.setForeground(new java.awt.Color(46, 125, 50));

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
                                .addComponent(lblKategori)
                                .addComponent(lblData))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbData, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 660, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnHapus)
                            .addGap(16, 16, 16)
                            .addComponent(lblStatus)))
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
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblKategori)
                        .addComponent(cmbKategori))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblData)
                        .addComponent(cmbData))
                    .addGap(12, 12, 12)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnHapus)
                        .addComponent(lblStatus))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKategoriActionPerformed
        if (!sedangIsi) {
            isiDaftarData();
        }
    }//GEN-LAST:event_cmbKategoriActionPerformed

    private void cmbDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDataActionPerformed
        if (!sedangIsi) {
            tampilKomentar();
        }
    }//GEN-LAST:event_cmbDataActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        int baris = tblKomentar.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih dulu komentar di tabel");
            return;
        }
        String nama = ambil(tblKomentar, baris, "Nama");
        int jawab = JOptionPane.showConfirmDialog(this,
                "Hapus komentar dari \"" + nama + "\"?", "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION && hapusKomentar(Integer.parseInt(ambil(tblKomentar, baris, "ID")))) {
            tampilKomentar();
            tampilStatus("Komentar dari \"" + nama + "\" dihapus");
        }
    }//GEN-LAST:event_btnHapusActionPerformed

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
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes FormKomentar");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new FormKomentar(new loginCrud()));
            jendela.pack();
            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JComboBox<String> cmbData;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblData;
    private javax.swing.JLabel lblKategori;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblKomentar;
    // End of variables declaration//GEN-END:variables
}
