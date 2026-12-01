package week_04;

public class frm_DESCS extends javax.swing.JFrame {

    private LabUi ui;

    private void loadKey(boolean alice) {
        ui.run("Đang đọc khóa...", () -> LocalExchange.loadDesKey(alice), key -> {
            txt_key.setText(key);
            ui.message("Đã nạp khóa " + (alice ? "Alice." : "Bob."), true);
        }, this::error);
    }

    private void error(Throwable error) {
        ui.message(LabUi.error(error), false);
    }

    public frm_DESCS() {
        initComponents();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        ui = new LabUi(this, lbl_status);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("DES với khóa Diffie–Hellman");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));

        lbl_key = new javax.swing.JLabel();
        lbl_key.setText("Khóa HEX");

        txt_key = new javax.swing.JTextField();
        txt_key.setText("");

        btn_alicekey = new javax.swing.JButton();
        btn_alicekey.setText("Open Alice's Key");
        btn_alicekey.addActionListener(this::btn_alicekeyActionPerformed);

        btn_bobkey = new javax.swing.JButton();
        btn_bobkey.setText("Open Bob's Key");
        btn_bobkey.addActionListener(this::btn_bobkeyActionPerformed);

        lbl_plain = new javax.swing.JLabel();
        lbl_plain.setText("Bản rõ (UTF-8)");

        txt_plaintext = new javax.swing.JTextArea();
        txt_plaintext.setLineWrap(true);
        txt_plaintext_scroll = new javax.swing.JScrollPane(txt_plaintext);

        lbl_cipher = new javax.swing.JLabel();
        lbl_cipher.setText("Bản mã (Base64)");

        txt_ciphertext = new javax.swing.JTextArea();
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext_scroll = new javax.swing.JScrollPane(txt_ciphertext);

        btn_encrypt = new javax.swing.JButton();
        btn_encrypt.setText("Encrypt");
        btn_encrypt.addActionListener(this::btn_encryptActionPerformed);

        btn_decrypt = new javax.swing.JButton();
        btn_decrypt.setText("Decrypt");
        btn_decrypt.addActionListener(this::btn_decryptActionPerformed);

        btn_save = new javax.swing.JButton();
        btn_save.setText("Save to File");
        btn_save.addActionListener(this::btn_saveActionPerformed);

        btn_open = new javax.swing.JButton();
        btn_open.setText("Open File");
        btn_open.addActionListener(this::btn_openActionPerformed);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Nạp khóa Alice hoặc Bob để bắt đầu.");

        setTitle("DESCS | DES với khóa Diffie–Hellman");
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
                    .addComponent(lbl_key, 70, 70, 70)
                    .addGap(10)
                    .addComponent(txt_key, 145, 204, Short.MAX_VALUE)
                    .addGap(10)
                    .addComponent(btn_alicekey, 170, 170, 170)
                    .addGap(10)
                    .addComponent(btn_bobkey, 170, 170, 170)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_plain, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(txt_plaintext_scroll, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_cipher, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(txt_ciphertext_scroll, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_encrypt, 125, 125, 125)
                    .addGap(10)
                    .addComponent(btn_decrypt, 125, 125, 125)
                    .addGap(10)
                    .addComponent(btn_save, 130, 130, 130)
                    .addGap(10)
                    .addComponent(btn_open, 130, 130, 130)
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
                    .addComponent(lbl_key, 24, 24, 24)
                    .addComponent(txt_key, 30, 30, 30)
                    .addComponent(btn_alicekey, 34, 34, 34)
                    .addComponent(btn_bobkey, 34, 34, 34))
                .addGap(8)
                .addComponent(lbl_plain, 24, 24, 24)
                .addGap(8)
                .addComponent(txt_plaintext_scroll, 75, 85, Short.MAX_VALUE)
                .addGap(8)
                .addComponent(lbl_cipher, 24, 24, 24)
                .addGap(8)
                .addComponent(txt_ciphertext_scroll, 75, 100, Short.MAX_VALUE)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_encrypt, 34, 34, 34)
                    .addComponent(btn_decrypt, 34, 34, 34)
                    .addComponent(btn_save, 34, 34, 34)
                    .addComponent(btn_open, 34, 34, 34))
                .addGap(8)
                .addComponent(lbl_status, 24, 24, 24)
                .addGap(18)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_alicekeyActionPerformed(java.awt.event.ActionEvent event) {
        loadKey(true);
    }

    private void btn_bobkeyActionPerformed(java.awt.event.ActionEvent event) {
        loadKey(false);
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent event) {
        String plain = txt_plaintext.getText();
        String key = txt_key.getText();
        ui.recorded("DESCS", "ENCRYPT", "Đang mã hóa...", () -> CryptoUtil.encryptDes(plain, key),
                txt_ciphertext::setText, "Đã mã hóa DES-CBC.", this::error);
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent event) {
        String cipher = txt_ciphertext.getText();
        String key = txt_key.getText();
        ui.recorded("DESCS", "DECRYPT", "Đang giải mã...", () -> CryptoUtil.decryptDes(cipher, key),
                txt_plaintext::setText, "Đã giải mã DES-CBC.", this::error);
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent event) {
        var file = FileTextIO.choose(this, true);
        if (file != null) {
            String cipher = txt_ciphertext.getText();
            ui.run("Đang lưu...", () -> FileTextIO.write(file, cipher),
                    path -> ui.message("Đã lưu " + path.getFileName() + ".", true), this::error);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent event) {
        var file = FileTextIO.choose(this, false);
        if (file != null) {
            ui.run("Đang mở...", () -> FileTextIO.read(file), text -> {
                txt_ciphertext.setText(text);
                ui.message("Đã mở " + file.getFileName() + ".", true);
            }, this::error);
        }
    }

    public static void main(String[] args) {
        LabUi.show(frm_DESCS::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_key;
    private javax.swing.JTextField txt_key;
    private javax.swing.JButton btn_alicekey;
    private javax.swing.JButton btn_bobkey;
    private javax.swing.JLabel lbl_plain;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JScrollPane txt_plaintext_scroll;
    private javax.swing.JLabel lbl_cipher;
    private javax.swing.JTextArea txt_ciphertext;
    private javax.swing.JScrollPane txt_ciphertext_scroll;
    private javax.swing.JButton btn_encrypt;
    private javax.swing.JButton btn_decrypt;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_open;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
