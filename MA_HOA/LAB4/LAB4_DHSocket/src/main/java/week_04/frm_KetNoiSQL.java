package week_04;

public class frm_KetNoiSQL extends javax.swing.JFrame {

    private LabUi ui;

    public frm_KetNoiSQL() {
        initComponents();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        ui = new LabUi(this, lbl_status);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Kết nối SQL Server");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));

        lbl_host = new javax.swing.JLabel();
        lbl_host.setText("Máy chủ");

        txt_host = new javax.swing.JTextField();
        txt_host.setText("127.0.0.1");

        lbl_port = new javax.swing.JLabel();
        lbl_port.setText("Cổng");

        txt_port = new javax.swing.JTextField();
        txt_port.setText("14333");

        lbl_database = new javax.swing.JLabel();
        lbl_database.setText("Cơ sở dữ liệu");

        txt_database = new javax.swing.JTextField();
        txt_database.setText("LAB4_DHSocket");

        lbl_user = new javax.swing.JLabel();
        lbl_user.setText("Tài khoản SQL");

        txt_user = new javax.swing.JTextField();
        txt_user.setText("lab4_user");

        lbl_password = new javax.swing.JLabel();
        lbl_password.setText("Mật khẩu");

        txt_password = new javax.swing.JPasswordField();
        txt_password.setText("");

        chk_trust = new javax.swing.JCheckBox();
        chk_trust.setText("Tin chứng chỉ máy chủ (SQL Server thực hành)");
        chk_trust.setSelected(true);

        btn_test = new javax.swing.JButton();
        btn_test.setText("Test Connection");
        btn_test.addActionListener(this::btn_testActionPerformed);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Nhập mật khẩu tài khoản LAB4 rồi kiểm tra kết nối.");

        setTitle("Kết nối SQL Server | LAB 4");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_title, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_host, 130, 130, 130)
                    .addGap(10)
                    .addComponent(txt_host, 260, 260, 260)
                    .addGap(10)
                    .addComponent(lbl_port, 75, 75, 75)
                    .addGap(10)
                    .addComponent(txt_port, 95, 95, 95)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_database, 130, 130, 130)
                    .addGap(10)
                    .addComponent(txt_database, 260, 260, 260)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_user, 130, 130, 130)
                    .addGap(10)
                    .addComponent(txt_user, 260, 260, 260)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_password, 130, 130, 130)
                    .addGap(10)
                    .addComponent(txt_password, 260, 260, 260)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(chk_trust, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_test, 160, 160, 160)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_status, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(18)
                .addComponent(lbl_title, 36, 36, 36)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_host, 24, 24, 24)
                    .addComponent(txt_host, 30, 30, 30)
                    .addComponent(lbl_port, 24, 24, 24)
                    .addComponent(txt_port, 30, 30, 30))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_database, 24, 24, 24)
                    .addComponent(txt_database, 30, 30, 30))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_user, 24, 24, 24)
                    .addComponent(txt_user, 30, 30, 30))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_password, 24, 24, 24)
                    .addComponent(txt_password, 30, 30, 30))
                .addGap(8)
                .addComponent(chk_trust, 30, 30, 30)
                .addGap(8)
                .addComponent(btn_test, 34, 34, 34)
                .addGap(8)
                .addComponent(lbl_status, 24, 24, 24)
                .addGap(18)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_testActionPerformed(java.awt.event.ActionEvent event) {
        String host = txt_host.getText().strip();
        String port = txt_port.getText();
        String database = txt_database.getText().strip();
        String user = txt_user.getText().strip();
        char[] entered = txt_password.getPassword();
        String password = new String(entered);
        java.util.Arrays.fill(entered, '\0');
        boolean trust = chk_trust.isSelected();
        ui.run("Đang kiểm tra SQL Server...", () -> {
            DbConfig config = new DbConfig(host, SocketProtocol.parsePort(port), database, user, password, trust);
            HistoryDao.recent(config);
            return config;
        }, config -> {
            config.activate();
            txt_password.setText("");
            ui.message("Đã kết nối " + config.database() + ". Có thể ghi và xem lịch sử.", true);
        }, error -> ui.message(LabUi.error(error), false));
    }

    public static void main(String[] args) {
        LabUi.show(frm_KetNoiSQL::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_host;
    private javax.swing.JTextField txt_host;
    private javax.swing.JLabel lbl_port;
    private javax.swing.JTextField txt_port;
    private javax.swing.JLabel lbl_database;
    private javax.swing.JTextField txt_database;
    private javax.swing.JLabel lbl_user;
    private javax.swing.JTextField txt_user;
    private javax.swing.JLabel lbl_password;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JCheckBox chk_trust;
    private javax.swing.JButton btn_test;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
