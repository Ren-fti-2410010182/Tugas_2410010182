package Frame;

import CRUD.loginCrud;
import java.awt.CardLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class MenuAdmin extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuAdmin.class.getName());

    private FormDashboard utama;
    private loginCrud crud;
    private FormDestinasi panelDestinasi;
    private FormAkomodasi panelAkomodasi;
    private FormKuliner panelKuliner;
    private FormSeniBudaya panelSeni;
    private FormKomentar panelKomentar;
    private FormPesan panelPesan;
    private FormAdmin panelAdmin;
    private JButton[] tombolMenu;

    public MenuAdmin(FormDashboard utama, loginCrud crud) {
        this.utama = utama;
        this.crud = crud;
        initComponents();

        panelDestinasi = new FormDestinasi(crud);
        panelAkomodasi = new FormAkomodasi(crud);
        panelKuliner = new FormKuliner(crud);
        panelSeni = new FormSeniBudaya(crud);
        panelKomentar = new FormKomentar(crud);
        panelPesan = new FormPesan(crud);
        panelAdmin = new FormAdmin(crud);

        panelKonten.add(panelDestinasi, "destinasi");
        panelKonten.add(panelAkomodasi, "akomodasi");
        panelKonten.add(panelKuliner, "kuliner");
        panelKonten.add(panelSeni, "seni");
        panelKonten.add(panelKomentar, "komentar");
        panelKonten.add(panelPesan, "pesan");
        panelKonten.add(panelAdmin, "admin");

        tombolMenu = new JButton[]{btnDestinasi, btnAkomodasi, btnKuliner, btnSeni, btnKomentar, btnPesan, btnAdmin};
        tampilkan("destinasi", btnDestinasi);
    }

    public void setUsername(String username) {
        lblSapa.setText("Masuk sebagai: " + username);
    }

    public void bukaAwal() {
        tampilkan("destinasi", btnDestinasi);
        panelDestinasi.muatUlang();
    }

    private void tampilkan(String namaKartu, JButton tombolAktif) {
        CardLayout kartu = (CardLayout) panelKonten.getLayout();
        kartu.show(panelKonten, namaKartu);
        for (JButton tombol : tombolMenu) {
            tombol.setFont(tombol.getFont().deriveFont(java.awt.Font.PLAIN));
        }
        tombolAktif.setFont(tombolAktif.getFont().deriveFont(java.awt.Font.BOLD));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblSapa = new javax.swing.JLabel();
        lblKonten = new javax.swing.JLabel();
        btnDestinasi = new javax.swing.JButton();
        btnAkomodasi = new javax.swing.JButton();
        btnKuliner = new javax.swing.JButton();
        btnSeni = new javax.swing.JButton();
        lblKelola = new javax.swing.JLabel();
        btnKomentar = new javax.swing.JButton();
        btnPesan = new javax.swing.JButton();
        btnAdmin = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        panelKonten = new javax.swing.JPanel();

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblJudul.setText("Menu Admin");

        lblSapa.setText("Masuk sebagai: admin");

        lblKonten.setFont(new java.awt.Font("Segoe UI", 1, 13));
        lblKonten.setText("Kelola konten");

        btnDestinasi.setText("Destinasi");
        btnDestinasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDestinasiActionPerformed(evt);
            }
        });

        btnAkomodasi.setText("Akomodasi");
        btnAkomodasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAkomodasiActionPerformed(evt);
            }
        });

        btnKuliner.setText("Kuliner");
        btnKuliner.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKulinerActionPerformed(evt);
            }
        });

        btnSeni.setText("Seni Budaya");
        btnSeni.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSeniActionPerformed(evt);
            }
        });

        lblKelola.setFont(new java.awt.Font("Segoe UI", 1, 13));
        lblKelola.setText("Pengunjung dan admin");

        btnKomentar.setText("Moderasi Komentar");
        btnKomentar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKomentarActionPerformed(evt);
            }
        });

        btnPesan.setText("Pesan Masuk");
        btnPesan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesanActionPerformed(evt);
            }
        });

        btnAdmin.setText("Data Admin");
        btnAdmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdminActionPerformed(evt);
            }
        });

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        panelKonten.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblJudul)
                        .addComponent(lblSapa)
                        .addComponent(lblKonten)
                        .addComponent(btnDestinasi, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAkomodasi, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnKuliner, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSeni, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblKelola)
                        .addComponent(btnKomentar, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnPesan, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addComponent(panelKonten, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(lblJudul)
                    .addGap(2, 2, 2)
                    .addComponent(lblSapa)
                    .addGap(16, 16, 16)
                    .addComponent(lblKonten)
                    .addGap(6, 6, 6)
                    .addComponent(btnDestinasi, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnAkomodasi, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnKuliner, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnSeni, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addGap(8, 8, 8)
                    .addComponent(lblKelola)
                    .addGap(6, 6, 6)
                    .addComponent(btnKomentar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnPesan, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16))
                .addComponent(panelKonten, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnDestinasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDestinasiActionPerformed
        tampilkan("destinasi", btnDestinasi);
        panelDestinasi.muatUlang();
    }//GEN-LAST:event_btnDestinasiActionPerformed

    private void btnAkomodasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAkomodasiActionPerformed
        tampilkan("akomodasi", btnAkomodasi);
        panelAkomodasi.muatUlang();
    }//GEN-LAST:event_btnAkomodasiActionPerformed

    private void btnKulinerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKulinerActionPerformed
        tampilkan("kuliner", btnKuliner);
        panelKuliner.muatUlang();
    }//GEN-LAST:event_btnKulinerActionPerformed

    private void btnSeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSeniActionPerformed
        tampilkan("seni", btnSeni);
        panelSeni.muatUlang();
    }//GEN-LAST:event_btnSeniActionPerformed

    private void btnKomentarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKomentarActionPerformed
        tampilkan("komentar", btnKomentar);
        panelKomentar.muatUlang();
    }//GEN-LAST:event_btnKomentarActionPerformed

    private void btnPesanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesanActionPerformed
        tampilkan("pesan", btnPesan);
        panelPesan.muatUlang();
    }//GEN-LAST:event_btnPesanActionPerformed

    private void btnAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdminActionPerformed
        tampilkan("admin", btnAdmin);
        panelAdmin.muatUlang();
    }//GEN-LAST:event_btnAdminActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION && utama != null) {
            utama.keluarAdmin();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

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
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes MenuAdmin");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new MenuAdmin(null, new loginCrud()));
            jendela.pack();
            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdmin;
    private javax.swing.JButton btnAkomodasi;
    private javax.swing.JButton btnDestinasi;
    private javax.swing.JButton btnKomentar;
    private javax.swing.JButton btnKuliner;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPesan;
    private javax.swing.JButton btnSeni;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKelola;
    private javax.swing.JLabel lblKonten;
    private javax.swing.JLabel lblSapa;
    private javax.swing.JPanel panelKonten;
    // End of variables declaration//GEN-END:variables
}
