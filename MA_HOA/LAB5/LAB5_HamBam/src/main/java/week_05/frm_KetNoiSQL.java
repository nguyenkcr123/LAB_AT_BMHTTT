package week_05;

import java.util.Arrays;

public class frm_KetNoiSQL extends javax.swing.JFrame {
    public frm_KetNoiSQL() {
        initComponents();
        DbConfig active = DbConfig.active();
        if (active != null) {
            txt_server.setText(active.host);
            txt_port.setText(Integer.toString(active.port));
            txt_db.setText(active.database);
            txt_user.setText(active.user);
            chk_trust.setSelected(active.trustCertificate);
            showConnected(active);
        }
        setLocationRelativeTo(null);
    }

    private void showConnected(DbConfig config) {
        LabUi.status(lbl_status, "Đã kết nối " + config.database + " tại " + config.host + ":" + config.port + ".");
    }

    private void btn_testActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_testActionPerformed
        String host = txt_server.getText().strip();
        String port = txt_port.getText().strip();
        String database = txt_db.getText().strip();
        String username = txt_user.getText().strip();
        char[] password = txt_password.getPassword();
        boolean trust = chk_trust.isSelected();
        LabUi.run(this, lbl_status, () -> {
            try {
                int portNumber;
                try {
                    portNumber = Integer.parseInt(port);
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Cổng TCP phải là số nguyên từ 1 đến 65535.", ex);
                }
                DbConfig config = new DbConfig(host, portNumber, database, username, password, trust);
                config.test();
                return config;
            } finally {
                Arrays.fill(password, '\0');
            }
        }, config -> {
            config.activate();
            txt_password.setText("");
            showConnected(config);
        }, btn_test, btn_history, txt_server, txt_port, txt_db, txt_user, txt_password, chk_trust);
    }//GEN-LAST:event_btn_testActionPerformed

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_historyActionPerformed
        new frm_LichSu().setVisible(true);
    }//GEN-LAST:event_btn_historyActionPerformed

    public static void main(String[] args) {
        LabUi.launch(frm_KetNoiSQL::new);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_server = new javax.swing.JLabel();
        txt_server = new javax.swing.JTextField();
        lbl_port = new javax.swing.JLabel();
        txt_port = new javax.swing.JTextField();
        lbl_db = new javax.swing.JLabel();
        txt_db = new javax.swing.JTextField();
        lbl_user = new javax.swing.JLabel();
        txt_user = new javax.swing.JTextField();
        lbl_password = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        chk_trust = new javax.swing.JCheckBox();
        btn_test = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LAB 5 | Kết nối SQL Server");

        lbl_title.setText("Kết nối Microsoft SQL Server");
        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 25));
        lbl_title.setForeground(new java.awt.Color(0x17345a));
        lbl_server.setText("Máy chủ");
        txt_server.setText("127.0.0.1");
        lbl_port.setText("Cổng TCP");
        txt_port.setText("14333");
        lbl_db.setText("Cơ sở dữ liệu");
        txt_db.setText("LAB5_HamBam");
        lbl_user.setText("Tài khoản SQL");
        txt_user.setText("lab5_user");
        lbl_password.setText("Mật khẩu SQL");
        chk_trust.setText("Tin cậy chứng chỉ SQL Server trên máy lab");
        chk_trust.setSelected(true);
        btn_test.setText("Kiểm tra kết nối");
        btn_test.addActionListener(this::btn_testActionPerformed);
        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(this::btn_historyActionPerformed);
        lbl_status.setText("Nhập mật khẩu tài khoản SQL đã tạo bằng script 02.");
        lbl_status.setForeground(new java.awt.Color(0x4c6078));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_title, 72, 650, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_server, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_server, 72, 515, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_port, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_port, 72, 515, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_db, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_db, 72, 515, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_user, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_user, 72, 515, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_password, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_password, 72, 515, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(chk_trust, 72, 650, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_test, 165, 165, 165)
                        .addGap(10)
                        .addComponent(btn_history, 150, 150, 150)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_status, 72, 650, 32767)
                        .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(15)
                        .addComponent(lbl_title, 39, 39, 39)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_server, 26, 26, 26)
                                .addComponent(txt_server, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_port, 26, 26, 26)
                                .addComponent(txt_port, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_db, 26, 26, 26)
                                .addComponent(txt_db, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_user, 26, 26, 26)
                                .addComponent(txt_user, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_password, 26, 26, 26)
                                .addComponent(txt_password, 33, 33, 33))
                        .addGap(6)
                        .addComponent(chk_trust, 33, 33, 33)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(btn_test, 33, 33, 33)
                                .addComponent(btn_history, 33, 33, 33))
                        .addGap(6)
                        .addComponent(lbl_status, 25, 25, 25)
                        .addGap(17)));
        pack();
    }//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_server;
    private javax.swing.JTextField txt_server;
    private javax.swing.JLabel lbl_port;
    private javax.swing.JTextField txt_port;
    private javax.swing.JLabel lbl_db;
    private javax.swing.JTextField txt_db;
    private javax.swing.JLabel lbl_user;
    private javax.swing.JTextField txt_user;
    private javax.swing.JLabel lbl_password;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JCheckBox chk_trust;
    private javax.swing.JButton btn_test;
    private javax.swing.JButton btn_history;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
