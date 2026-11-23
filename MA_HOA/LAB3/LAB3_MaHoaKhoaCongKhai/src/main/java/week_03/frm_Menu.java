package week_03;

public class frm_Menu extends javax.swing.JFrame {

    public frm_Menu() {
        initComponents();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Mã hóa khóa công khai");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));

        lbl_subtitle = new javax.swing.JLabel();
        lbl_subtitle.setText("LAB 3  ·  An toàn và bảo mật thông tin");

        btn_rsa = new javax.swing.JButton();
        btn_rsa.setText("3.2  RSA");
        btn_rsa.addActionListener(this::btn_rsaActionPerformed);

        btn_ecc = new javax.swing.JButton();
        btn_ecc.setText("3.3  ECC");
        btn_ecc.addActionListener(this::btn_eccActionPerformed);

        btn_hybrid = new javax.swing.JButton();
        btn_hybrid.setText("3.4  RSA + AES");
        btn_hybrid.addActionListener(this::btn_hybridActionPerformed);

        btn_ecdsa = new javax.swing.JButton();
        btn_ecdsa.setText("3.5  Chữ ký ECDSA");
        btn_ecdsa.addActionListener(this::btn_ecdsaActionPerformed);

        btn_sql = new javax.swing.JButton();
        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(this::btn_sqlActionPerformed);

        btn_history = new javax.swing.JButton();
        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(this::btn_historyActionPerformed);

        lbl_console = new javax.swing.JLabel();
        lbl_console.setText("Bài 3.1  ·  Chạy RSADemo.java bằng Run File trong NetBeans.");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 3 - Mã hóa khóa công khai");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_title, 450, 650, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_subtitle, 450, 650, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(btn_rsa, 319, 319, 319)
                        .addGap(12)
                        .addComponent(btn_ecc, 319, 319, 319)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(btn_hybrid, 319, 319, 319)
                        .addGap(12)
                        .addComponent(btn_ecdsa, 319, 319, 319)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(btn_sql, 319, 319, 319)
                        .addGap(12)
                        .addComponent(btn_history, 319, 319, 319)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_console, 450, 650, Short.MAX_VALUE)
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
                            .addComponent(btn_rsa, 34, 34, 34)
                            .addComponent(btn_ecc, 34, 34, 34))
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(btn_hybrid, 34, 34, 34)
                            .addComponent(btn_ecdsa, 34, 34, 34))
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(btn_sql, 34, 34, 34)
                            .addComponent(btn_history, 34, 34, 34))
                .addGap(9)
                .addComponent(lbl_console, 26, 26, 26)
                .addGap(20)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_rsaActionPerformed(java.awt.event.ActionEvent event) {
        new frm_RSA().setVisible(true);
    }

    private void btn_eccActionPerformed(java.awt.event.ActionEvent event) {
        new frm_ECC().setVisible(true);
    }

    private void btn_hybridActionPerformed(java.awt.event.ActionEvent event) {
        new frm_RSA_AES().setVisible(true);
    }

    private void btn_ecdsaActionPerformed(java.awt.event.ActionEvent event) {
        new frm_ECC_Signature().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent event) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent event) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        LabUi.show(frm_Menu::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_subtitle;
    private javax.swing.JButton btn_rsa;
    private javax.swing.JButton btn_ecc;
    private javax.swing.JButton btn_hybrid;
    private javax.swing.JButton btn_ecdsa;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_history;
    private javax.swing.JLabel lbl_console;
    // End of variables declaration//GEN-END:variables
}
