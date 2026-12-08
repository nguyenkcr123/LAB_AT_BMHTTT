package week_05;

import java.util.Arrays;

public class frm_BCrypt extends javax.swing.JFrame {
    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private String readPassword() {
        char[] characters = txt_password.getPassword();
        try {
            return new String(characters);
        } finally {
            Arrays.fill(characters, '\0');
        }
    }

    private <T> void run(java.util.concurrent.Callable<T> work, java.util.function.Consumer<T> show) {
        lbl_result.setText(" ");
        LabUi.run(this, lbl_status, work, show,
                btn_hash, btn_verify, btn_register, btn_login, txt_user, txt_password, txt_hash);
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_hashActionPerformed
        String password = readPassword();
        run(() -> BCryptUtil.hash(password), hash -> {
            txt_hash.setText(hash);
            LabUi.status(lbl_status, "Đã băm. Bấm lại để tạo chuỗi mới với salt khác.");
        });
    }//GEN-LAST:event_btn_hashActionPerformed

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_verifyActionPerformed
        String password = readPassword();
        String hash = txt_hash.getText().strip();
        run(() -> BCryptUtil.verify(password, hash), matches -> {
            LabUi.verdict(lbl_result, matches, "ĐÚNG mật khẩu", "SAI mật khẩu");
            LabUi.status(lbl_status, "Đã đối chiếu với chuỗi BCrypt trong ô.");
        });
    }//GEN-LAST:event_btn_verifyActionPerformed

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registerActionPerformed
        String username = txt_user.getText();
        String password = readPassword();
        run(() -> {
            UserDao.register(DbConfig.requireActive(), username, password);
            return "SQL Server đã lưu chuỗi BCrypt.";
        }, message -> {
            LabUi.verdict(lbl_result, true, "ĐĂNG KÝ THÀNH CÔNG", "");
            LabUi.status(lbl_status, message);
        });
    }//GEN-LAST:event_btn_registerActionPerformed

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_loginActionPerformed
        String username = txt_user.getText();
        String password = readPassword();
        run(() -> UserDao.login(DbConfig.requireActive(), username, password), matches -> {
            LabUi.verdict(lbl_result, matches, "ĐĂNG NHẬP THÀNH CÔNG", "SAI TÊN ĐĂNG NHẬP HOẶC MẬT KHẨU");
            LabUi.status(lbl_status, "Đã ghi lịch sử đăng nhập trên SQL Server.");
        });
    }//GEN-LAST:event_btn_loginActionPerformed

    public static void main(String[] args) {
        LabUi.launch(frm_BCrypt::new);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_note = new javax.swing.JLabel();
        lbl_user = new javax.swing.JLabel();
        txt_user = new javax.swing.JTextField();
        lbl_password = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        btn_hash = new javax.swing.JButton();
        btn_verify = new javax.swing.JButton();
        lbl_hash = new javax.swing.JLabel();
        txt_hash = new javax.swing.JTextField();
        btn_register = new javax.swing.JButton();
        btn_login = new javax.swing.JButton();
        lbl_result = new javax.swing.JLabel();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LAB 5.5 | BCrypt");

        lbl_title.setText("Băm và xác thực mật khẩu bằng BCrypt");
        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 25));
        lbl_title.setForeground(new java.awt.Color(0x17345a));
        lbl_note.setText("Cost 12 · Salt ngẫu nhiên mỗi lần băm · Từ 8 ký tự, tối đa 72 byte UTF-8");
        lbl_note.setForeground(new java.awt.Color(0x4c6078));
        lbl_user.setText("Tên đăng nhập");
        txt_user.setText("sinhvien01");
        lbl_password.setText("Mật khẩu");
        btn_hash.setText("Băm mật khẩu");
        btn_hash.addActionListener(this::btn_hashActionPerformed);
        btn_verify.setText("Đối chiếu BCrypt");
        btn_verify.addActionListener(this::btn_verifyActionPerformed);
        lbl_hash.setText("Chuỗi BCrypt");
        txt_hash.setFont(new java.awt.Font("Monospaced", 0, 13));
        btn_register.setText("Đăng ký SQL");
        btn_register.addActionListener(this::btn_registerActionPerformed);
        btn_login.setText("Đăng nhập SQL");
        btn_login.addActionListener(this::btn_loginActionPerformed);
        lbl_result.setText(" ");
        lbl_result.setFont(new java.awt.Font("Segoe UI", 1, 19));
        lbl_status.setText("Dùng ô Chuỗi BCrypt để thử đối chiếu hoặc đăng ký tài khoản trên SQL Server.");
        lbl_status.setForeground(new java.awt.Color(0x4c6078));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_title, 72, 730, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_note, 72, 730, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_user, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_user, 72, 595, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_password, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_password, 72, 595, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_hash, 157, 157, 157)
                        .addGap(10)
                        .addComponent(btn_verify, 157, 157, 157)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_hash, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_hash, 72, 595, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_register, 157, 157, 157)
                        .addGap(10)
                        .addComponent(btn_login, 157, 157, 157)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_result, 72, 730, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_status, 72, 730, 32767)
                        .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(15)
                        .addComponent(lbl_title, 39, 39, 39)
                        .addGap(6)
                        .addComponent(lbl_note, 23, 23, 23)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_user, 26, 26, 26)
                                .addComponent(txt_user, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_password, 26, 26, 26)
                                .addComponent(txt_password, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(btn_hash, 33, 33, 33)
                                .addComponent(btn_verify, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_hash, 26, 26, 26)
                                .addComponent(txt_hash, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(btn_register, 33, 33, 33)
                                .addComponent(btn_login, 33, 33, 33))
                        .addGap(6)
                        .addComponent(lbl_result, 29, 29, 29)
                        .addGap(6)
                        .addComponent(lbl_status, 25, 25, 25)
                        .addGap(17)));
        pack();
    }//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_note;
    private javax.swing.JLabel lbl_user;
    private javax.swing.JTextField txt_user;
    private javax.swing.JLabel lbl_password;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_verify;
    private javax.swing.JLabel lbl_hash;
    private javax.swing.JTextField txt_hash;
    private javax.swing.JButton btn_register;
    private javax.swing.JButton btn_login;
    private javax.swing.JLabel lbl_result;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
