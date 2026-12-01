package week_04;

public class frm_Menu extends javax.swing.JFrame {

    public frm_Menu() {
        initComponents();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Diffie–Hellman và TCP Socket");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));

        lbl_about = new javax.swing.JLabel();
        lbl_about.setText("LAB 4  ·  An toàn và bảo mật thông tin");

        lbl_exchange = new javax.swing.JLabel();
        lbl_exchange.setText("4.1  Trao đổi khóa và mã hóa DES");

        btn_alice = new javax.swing.JButton();
        btn_alice.setText("Alice");
        btn_alice.addActionListener(this::btn_aliceActionPerformed);

        btn_bob = new javax.swing.JButton();
        btn_bob.setText("Bob");
        btn_bob.addActionListener(this::btn_bobActionPerformed);

        btn_descs = new javax.swing.JButton();
        btn_descs.setText("DESCS");
        btn_descs.addActionListener(this::btn_descsActionPerformed);

        lbl_socket = new javax.swing.JLabel();
        lbl_socket.setText("4.2  Gửi thông điệp mã hóa qua TCP");

        btn_server = new javax.swing.JButton();
        btn_server.setText("Socket Server");
        btn_server.addActionListener(this::btn_serverActionPerformed);

        btn_client = new javax.swing.JButton();
        btn_client.setText("Socket Client");
        btn_client.addActionListener(this::btn_clientActionPerformed);

        lbl_database = new javax.swing.JLabel();
        lbl_database.setText("Lịch sử thực hành");

        btn_sql = new javax.swing.JButton();
        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(this::btn_sqlActionPerformed);

        btn_history = new javax.swing.JButton();
        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(this::btn_historyActionPerformed);

        setTitle("LAB 4 | Diffie–Hellman và TCP Socket");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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
                    .addComponent(lbl_about, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_exchange, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_alice, 210, 210, 210)
                    .addGap(10)
                    .addComponent(btn_bob, 210, 210, 210)
                    .addGap(10)
                    .addComponent(btn_descs, 210, 210, 210)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_socket, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_server, 320, 320, 320)
                    .addGap(10)
                    .addComponent(btn_client, 320, 320, 320)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_database, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_sql, 320, 320, 320)
                    .addGap(10)
                    .addComponent(btn_history, 320, 320, 320)
                    .addGap(22))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(18)
                .addComponent(lbl_title, 36, 36, 36)
                .addGap(8)
                .addComponent(lbl_about, 24, 24, 24)
                .addGap(8)
                .addComponent(lbl_exchange, 24, 24, 24)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_alice, 34, 34, 34)
                    .addComponent(btn_bob, 34, 34, 34)
                    .addComponent(btn_descs, 34, 34, 34))
                .addGap(8)
                .addComponent(lbl_socket, 24, 24, 24)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_server, 34, 34, 34)
                    .addComponent(btn_client, 34, 34, 34))
                .addGap(8)
                .addComponent(lbl_database, 24, 24, 24)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_sql, 34, 34, 34)
                    .addComponent(btn_history, 34, 34, 34))
                .addGap(18)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_aliceActionPerformed(java.awt.event.ActionEvent event) {
        new frm_Alice().setVisible(true);
    }

    private void btn_bobActionPerformed(java.awt.event.ActionEvent event) {
        new frm_Bob().setVisible(true);
    }

    private void btn_descsActionPerformed(java.awt.event.ActionEvent event) {
        new frm_DESCS().setVisible(true);
    }

    private void btn_serverActionPerformed(java.awt.event.ActionEvent event) {
        new frm_socket_Server().setVisible(true);
    }

    private void btn_clientActionPerformed(java.awt.event.ActionEvent event) {
        new frm_socket_Client().setVisible(true);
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
    private javax.swing.JLabel lbl_about;
    private javax.swing.JLabel lbl_exchange;
    private javax.swing.JButton btn_alice;
    private javax.swing.JButton btn_bob;
    private javax.swing.JButton btn_descs;
    private javax.swing.JLabel lbl_socket;
    private javax.swing.JButton btn_server;
    private javax.swing.JButton btn_client;
    private javax.swing.JLabel lbl_database;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_history;
    // End of variables declaration//GEN-END:variables
}
