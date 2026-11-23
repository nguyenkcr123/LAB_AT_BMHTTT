package week_03;

public class frm_KetNoiSQL extends javax.swing.JFrame {
    private final LabUi ui;

    public frm_KetNoiSQL() {
        initComponents();
        ui = new LabUi(this, lbl_status);
        updateAuthenticationFields();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Kết nối SQL Server");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));

        lbl_subtitle = new javax.swing.JLabel();
        lbl_subtitle.setText("Kiểm tra JDBC trước khi ghi lịch sử vào dbo.History.");

        lbl_server = new javax.swing.JLabel();
        lbl_server.setText("Máy chủ");

        txt_server = new javax.swing.JTextField();
        txt_server.setText("127.0.0.1");

        lbl_port = new javax.swing.JLabel();
        lbl_port.setText("Cổng");

        txt_port = new javax.swing.JTextField();
        txt_port.setText("14333");

        lbl_database = new javax.swing.JLabel();
        lbl_database.setText("Cơ sở dữ liệu");

        txt_database = new javax.swing.JTextField();
        txt_database.setText("LAB3_MaHoaKhoaCongKhai");

        chk_windows = new javax.swing.JCheckBox();
        chk_windows.setText("Dùng Windows Authentication");
        chk_windows.setSelected(true);
        chk_windows.addActionListener(this::chk_windowsActionPerformed);

        lbl_user = new javax.swing.JLabel();
        lbl_user.setText("Tài khoản SQL");

        txt_user = new javax.swing.JTextField();
        txt_user.setText("lab3_user");

        lbl_password = new javax.swing.JLabel();
        lbl_password.setText("Mật khẩu SQL");

        txt_password = new javax.swing.JPasswordField();

        chk_trust = new javax.swing.JCheckBox();
        chk_trust.setText("Tin chứng chỉ tự ký của SQL Server cục bộ");
        chk_trust.setSelected(true);

        btn_test = new javax.swing.JButton();
        btn_test.setText("Test Connection");
        btn_test.addActionListener(this::btn_testActionPerformed);

        btn_history = new javax.swing.JButton();
        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(this::btn_historyActionPerformed);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Chưa kết nối.");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kết nối SQL Server");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_title, 450, 640, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_subtitle, 450, 640, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_server, 108, 108, 108)
                        .addGap(12)
                        .addComponent(txt_server, 325, 325, 325)
                        .addGap(12)
                        .addComponent(lbl_port, 55, 55, 55)
                        .addGap(12)
                        .addComponent(txt_port, 116, 116, 116)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_database, 108, 108, 108)
                        .addGap(12)
                        .addComponent(txt_database, 520, 520, 520)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(chk_windows, 450, 640, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_user, 108, 108, 108)
                        .addGap(12)
                        .addComponent(txt_user, 520, 520, 520)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_password, 108, 108, 108)
                        .addGap(12)
                        .addComponent(txt_password, 520, 520, 520)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(chk_trust, 450, 640, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(btn_test, 160, 160, 160)
                        .addGap(12)
                        .addComponent(btn_history, 135, 135, 135)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_status, 450, 640, Short.MAX_VALUE)
                        .addGap(22))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(20)
                .addComponent(lbl_title, 39, 39, 39)
                .addGap(1)
                .addComponent(lbl_subtitle, 21, 21, 21)
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(lbl_server, 20, 20, 20)
                            .addComponent(txt_server, 30, 30, 30)
                            .addComponent(lbl_port, 20, 20, 20)
                            .addComponent(txt_port, 30, 30, 30))
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(lbl_database, 20, 20, 20)
                            .addComponent(txt_database, 30, 30, 30))
                .addGap(9)
                .addComponent(chk_windows, 28, 28, 28)
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(lbl_user, 20, 20, 20)
                            .addComponent(txt_user, 30, 30, 30))
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(lbl_password, 20, 20, 20)
                            .addComponent(txt_password, 30, 30, 30))
                .addGap(9)
                .addComponent(chk_trust, 28, 28, 28)
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(btn_test, 34, 34, 34)
                            .addComponent(btn_history, 34, 34, 34))
                .addGap(7)
                .addComponent(lbl_status, 29, 29, 29)
                .addGap(20)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void chk_windowsActionPerformed(java.awt.event.ActionEvent event) {
        updateAuthenticationFields();
    }

    private void btn_testActionPerformed(java.awt.event.ActionEvent event) {
        DbConfig config;
        char[] password = txt_password.getPassword();
        try {
            config = new DbConfig(txt_server.getText().strip(), Integer.parseInt(txt_port.getText().strip()),
                    txt_database.getText().strip(), txt_user.getText().strip(), password,
                    chk_windows.isSelected(), chk_trust.isSelected());
        } catch (NumberFormatException ex) {
            ui.message("Cổng SQL phải là một số từ 1 đến 65535.", false);
            return;
        } catch (IllegalArgumentException ex) {
            ui.message(ex.getMessage(), false);
            return;
        } finally {
            java.util.Arrays.fill(password, '\0');
        }
        ui.run("Đang kết nối SQL Server...", () -> {
            HistoryDao.checkHistory(config);
            DbConfig.activate(config);
            return config;
        }, connected -> {
            txt_password.setText("");
            ui.message("Kết nối JDBC thành công. Đã đọc được bảng dbo.History.", true);
        }, ex -> {
            config.clear();
            String detail = ex.getMessage() == null ? "" : ex.getMessage();
            String hint = detail.contains("integrated authentication")
                    ? " Thiếu thư viện Windows Authentication. Xem README."
                    : " Kiểm tra thông tin máy chủ, quyền và bảng dbo.History.";
            ui.message("Kết nối thất bại." + hint, false);
        });
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent event) {
        new frm_LichSu().setVisible(true);
    }

    private void updateAuthenticationFields() {
        boolean sqlLogin = !chk_windows.isSelected();
        txt_user.setEnabled(sqlLogin);
        txt_password.setEnabled(sqlLogin);
        if (!sqlLogin) {
            txt_password.setText("");
        }
    }

    public static void main(String[] args) {
        LabUi.show(frm_KetNoiSQL::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_subtitle;
    private javax.swing.JLabel lbl_server;
    private javax.swing.JTextField txt_server;
    private javax.swing.JLabel lbl_port;
    private javax.swing.JTextField txt_port;
    private javax.swing.JLabel lbl_database;
    private javax.swing.JTextField txt_database;
    private javax.swing.JCheckBox chk_windows;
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
