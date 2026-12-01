package week_04;

public class frm_Alice extends javax.swing.JFrame {

    private final LocalExchange exchange = new LocalExchange(true);
    private LabUi ui;

    private <T> void perform(String action, java.util.concurrent.Callable<T> work,
            java.util.function.Consumer<T> done, String message) {
        ui.recorded("Alice", action, "Đang xử lý...", work, done, message,
                error -> ui.message(LabUi.error(error), false));
    }

    private void clearOutput() {
        txt_secret.setText("");
        txt_fingerprint.setText("");
        txt_deskey.setText("");
    }

    public frm_Alice() {
        initComponents();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        ui = new LabUi(this, lbl_status);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Alice · Trao đổi khóa Diffie–Hellman");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));

        btn_generate = new javax.swing.JButton();
        btn_generate.setText("Alice's Key Generate");
        btn_generate.addActionListener(this::btn_generateActionPerformed);

        lbl_mykey = new javax.swing.JLabel();
        lbl_mykey.setText("Lưu khóa công khai vào data_lab4/A.pub");

        txt_mykey = new javax.swing.JTextArea();
        txt_mykey.setLineWrap(true);
        txt_mykey.setEditable(false);
        txt_mykey_scroll = new javax.swing.JScrollPane(txt_mykey);

        btn_display = new javax.swing.JButton();
        btn_display.setText("Bob's Key Display");
        btn_display.addActionListener(this::btn_displayActionPerformed);

        lbl_peerkey = new javax.swing.JLabel();
        lbl_peerkey.setText("Đọc khóa công khai từ data_lab4/B.pub");

        txt_peerkey = new javax.swing.JTextArea();
        txt_peerkey.setLineWrap(true);
        txt_peerkey.setEditable(false);
        txt_peerkey_scroll = new javax.swing.JScrollPane(txt_peerkey);

        btn_secret = new javax.swing.JButton();
        btn_secret.setText("Make Secret Key");
        btn_secret.addActionListener(this::btn_secretActionPerformed);

        lbl_secret = new javax.swing.JLabel();
        lbl_secret.setText("Bí mật chung (HEX)");

        txt_secret = new javax.swing.JTextArea();
        txt_secret.setLineWrap(true);
        txt_secret.setEditable(false);
        txt_secret_scroll = new javax.swing.JScrollPane(txt_secret);

        lbl_fingerprint = new javax.swing.JLabel();
        lbl_fingerprint.setText("Vân tay SHA-256");

        txt_fingerprint = new javax.swing.JTextField();
        txt_fingerprint.setText("");
        txt_fingerprint.setEditable(false);

        lbl_compare = new javax.swing.JLabel();
        lbl_compare.setText("So sánh với Bob.");

        btn_encryptkey = new javax.swing.JButton();
        btn_encryptkey.setText("Encrypt Secret Key");
        btn_encryptkey.addActionListener(this::btn_encryptkeyActionPerformed);

        lbl_deskey = new javax.swing.JLabel();
        lbl_deskey.setText("Khóa DES (HEX)");

        txt_deskey = new javax.swing.JTextField();
        txt_deskey.setText("");
        txt_deskey.setEditable(false);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Sẵn sàng.");

        setTitle("Alice | Trao đổi khóa Diffie–Hellman");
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
                    .addComponent(btn_generate, 195, 195, 195)
                    .addGap(10)
                    .addComponent(lbl_mykey, 230, 445, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(txt_mykey_scroll, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_display, 195, 195, 195)
                    .addGap(10)
                    .addComponent(lbl_peerkey, 230, 445, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(txt_peerkey_scroll, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_secret, 195, 195, 195)
                    .addGap(10)
                    .addComponent(lbl_secret, 210, 445, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(txt_secret_scroll, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_fingerprint, 185, 185, 185)
                    .addGap(10)
                    .addComponent(txt_fingerprint, 200, 200, 200)
                    .addGap(10)
                    .addComponent(lbl_compare, 245, 245, 245)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_encryptkey, 195, 195, 195)
                    .addGap(10)
                    .addComponent(lbl_deskey, 145, 145, 145)
                    .addGap(10)
                    .addComponent(txt_deskey, 210, 210, 210)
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
                    .addComponent(btn_generate, 34, 34, 34)
                    .addComponent(lbl_mykey, 24, 24, 24))
                .addGap(8)
                .addComponent(txt_mykey_scroll, 55, 55, Short.MAX_VALUE)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_display, 34, 34, 34)
                    .addComponent(lbl_peerkey, 24, 24, 24))
                .addGap(8)
                .addComponent(txt_peerkey_scroll, 55, 55, Short.MAX_VALUE)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_secret, 34, 34, 34)
                    .addComponent(lbl_secret, 24, 24, 24))
                .addGap(8)
                .addComponent(txt_secret_scroll, 66, 66, Short.MAX_VALUE)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_fingerprint, 24, 24, 24)
                    .addComponent(txt_fingerprint, 30, 30, 30)
                    .addComponent(lbl_compare, 24, 24, 24))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_encryptkey, 34, 34, 34)
                    .addComponent(lbl_deskey, 24, 24, 24)
                    .addComponent(txt_deskey, 30, 30, 30))
                .addGap(8)
                .addComponent(lbl_status, 24, 24, 24)
                .addGap(18)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_generateActionPerformed(java.awt.event.ActionEvent event) {
        perform("GENERATE_KEY", exchange::generate, key -> {
            txt_mykey.setText(key);
            txt_peerkey.setText("");
            clearOutput();
        }, "Đã lưu data_lab4/A.pub.");
    }

    private void btn_displayActionPerformed(java.awt.event.ActionEvent event) {
        txt_peerkey.setText("");
        clearOutput();
        perform("DISPLAY_KEY", exchange::displayPeer, txt_peerkey::setText, "Đã đọc data_lab4/B.pub.");
    }

    private void btn_secretActionPerformed(java.awt.event.ActionEvent event) {
        clearOutput();
        perform("MAKE_SECRET", exchange::makeSecret, result -> {
            txt_secret.setText(result.hex());
            txt_fingerprint.setText(result.fingerprint());
        }, "Đã tính bí mật chung. Hãy đối chiếu vân tay.");
    }

    private void btn_encryptkeyActionPerformed(java.awt.event.ActionEvent event) {
        txt_deskey.setText("");
        perform("DERIVE_DES", exchange::saveDesKey, txt_deskey::setText, "Đã lưu khóa DES vào data_lab4/A.txt.");
    }

    public static void main(String[] args) {
        LabUi.show(frm_Alice::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JButton btn_generate;
    private javax.swing.JLabel lbl_mykey;
    private javax.swing.JTextArea txt_mykey;
    private javax.swing.JScrollPane txt_mykey_scroll;
    private javax.swing.JButton btn_display;
    private javax.swing.JLabel lbl_peerkey;
    private javax.swing.JTextArea txt_peerkey;
    private javax.swing.JScrollPane txt_peerkey_scroll;
    private javax.swing.JButton btn_secret;
    private javax.swing.JLabel lbl_secret;
    private javax.swing.JTextArea txt_secret;
    private javax.swing.JScrollPane txt_secret_scroll;
    private javax.swing.JLabel lbl_fingerprint;
    private javax.swing.JTextField txt_fingerprint;
    private javax.swing.JLabel lbl_compare;
    private javax.swing.JButton btn_encryptkey;
    private javax.swing.JLabel lbl_deskey;
    private javax.swing.JTextField txt_deskey;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
