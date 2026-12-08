package week_05;

public class frm_Menu extends javax.swing.JFrame {
    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_md5ActionPerformed
        new frm_MD5().setVisible(true);
    }//GEN-LAST:event_btn_md5ActionPerformed

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_shaActionPerformed
        new frm_SHA().setVisible(true);
    }//GEN-LAST:event_btn_shaActionPerformed

    private void btn_fileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_fileActionPerformed
        new frm_FileHash().setVisible(true);
    }//GEN-LAST:event_btn_fileActionPerformed

    private void btn_sslActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_sslActionPerformed
        new frm_SSL().setVisible(true);
    }//GEN-LAST:event_btn_sslActionPerformed

    private void btn_bcryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_bcryptActionPerformed
        new frm_BCrypt().setVisible(true);
    }//GEN-LAST:event_btn_bcryptActionPerformed

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_sqlActionPerformed
        new frm_KetNoiSQL().setVisible(true);
    }//GEN-LAST:event_btn_sqlActionPerformed

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_historyActionPerformed
        new frm_LichSu().setVisible(true);
    }//GEN-LAST:event_btn_historyActionPerformed

    public static void main(String[] args) {
        LabUi.launch(frm_Menu::new);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_hash = new javax.swing.JLabel();
        btn_md5 = new javax.swing.JButton();
        btn_sha = new javax.swing.JButton();
        btn_file = new javax.swing.JButton();
        lbl_crypto = new javax.swing.JLabel();
        btn_ssl = new javax.swing.JButton();
        btn_bcrypt = new javax.swing.JButton();
        lbl_sql = new javax.swing.JLabel();
        btn_sql = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 5 | Hàm băm, chứng chỉ số và BCrypt");

        lbl_title.setText("LAB 5 — Hàm băm, chứng chỉ số và BCrypt");
        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 25));
        lbl_title.setForeground(new java.awt.Color(0x17345a));
        lbl_hash.setText("Hàm băm và kiểm tra toàn vẹn");
        lbl_hash.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btn_md5.setText("5.1   MD5");
        btn_md5.addActionListener(this::btn_md5ActionPerformed);
        btn_sha.setText("5.2   SHA");
        btn_sha.addActionListener(this::btn_shaActionPerformed);
        btn_file.setText("5.3   Toàn vẹn tệp");
        btn_file.addActionListener(this::btn_fileActionPerformed);
        lbl_crypto.setText("Chứng chỉ và mật khẩu");
        lbl_crypto.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btn_ssl.setText("5.4   Chứng chỉ X.509");
        btn_ssl.addActionListener(this::btn_sslActionPerformed);
        btn_bcrypt.setText("5.5   BCrypt");
        btn_bcrypt.addActionListener(this::btn_bcryptActionPerformed);
        lbl_sql.setText("SQL Server");
        lbl_sql.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(this::btn_sqlActionPerformed);
        btn_history.setText("Lịch sử thao tác");
        btn_history.addActionListener(this::btn_historyActionPerformed);
        lbl_status.setText("Kết nối SQL Server để đăng ký tài khoản và lưu lịch sử.");
        lbl_status.setForeground(new java.awt.Color(0x4c6078));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_title, 72, 660, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_hash, 72, 660, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_md5, 72, 213, 32767)
                        .addGap(10)
                        .addComponent(btn_sha, 72, 213, 32767)
                        .addGap(10)
                        .addComponent(btn_file, 72, 213, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_crypto, 72, 660, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_ssl, 72, 325, 32767)
                        .addGap(10)
                        .addComponent(btn_bcrypt, 72, 325, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_sql, 72, 660, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_sql, 72, 325, 32767)
                        .addGap(10)
                        .addComponent(btn_history, 72, 325, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_status, 72, 660, 32767)
                        .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(15)
                        .addComponent(lbl_title, 39, 39, 39)
                        .addGap(6)
                        .addComponent(lbl_hash, 24, 24, 24)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(btn_md5, 33, 33, 33)
                                .addComponent(btn_sha, 33, 33, 33)
                                .addComponent(btn_file, 33, 33, 33))
                        .addGap(6)
                        .addComponent(lbl_crypto, 24, 24, 24)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(btn_ssl, 33, 33, 33)
                                .addComponent(btn_bcrypt, 33, 33, 33))
                        .addGap(6)
                        .addComponent(lbl_sql, 24, 24, 24)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(btn_sql, 33, 33, 33)
                                .addComponent(btn_history, 33, 33, 33))
                        .addGap(6)
                        .addComponent(lbl_status, 25, 25, 25)
                        .addGap(17)));
        pack();
    }//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_hash;
    private javax.swing.JButton btn_md5;
    private javax.swing.JButton btn_sha;
    private javax.swing.JButton btn_file;
    private javax.swing.JLabel lbl_crypto;
    private javax.swing.JButton btn_ssl;
    private javax.swing.JButton btn_bcrypt;
    private javax.swing.JLabel lbl_sql;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_history;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
