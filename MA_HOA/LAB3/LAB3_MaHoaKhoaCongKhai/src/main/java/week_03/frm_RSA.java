package week_03;

public class frm_RSA extends javax.swing.JFrame {
    private final LabUi ui;
    private final CryptoActions crypto;
    private String lastPlaintext;
    private String lastCiphertext;

    public frm_RSA() {
        initComponents();
        ui = new LabUi(this, lbl_status);
        crypto = new CryptoActions(CryptoActions.Mode.RSA, ui);
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Mã hóa RSA");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));

        lbl_subtitle = new javax.swing.JLabel();
        lbl_subtitle.setText("RSA-OAEP  ·  SHA-256 và MGF1-SHA256");

        lbl_bits = new javax.swing.JLabel();
        lbl_bits.setText("Kích thước khóa");

        cbo_bits = new javax.swing.JComboBox<>();
        cbo_bits.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"2048", "3072"}));

        btn_generate = new javax.swing.JButton();
        btn_generate.setText("Generate Keys");
        btn_generate.addActionListener(this::btn_generateActionPerformed);

        lbl_keyinfo = new javax.swing.JLabel();
        lbl_keyinfo.setText("Chưa có khóa");

        lbl_plaintext = new javax.swing.JLabel();
        lbl_plaintext.setText("Bản rõ (UTF-8)");

        scroll_plaintext = new javax.swing.JScrollPane();

        txt_plaintext = new javax.swing.JTextArea();
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        txt_plaintext.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        lbl_ciphertext = new javax.swing.JLabel();
        lbl_ciphertext.setText("Bản mã (Base64)");

        scroll_ciphertext = new javax.swing.JScrollPane();

        txt_ciphertext = new javax.swing.JTextArea();
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 14));

        btn_encrypt = new javax.swing.JButton();
        btn_encrypt.setText("Encrypt");
        btn_encrypt.addActionListener(this::btn_encryptActionPerformed);

        btn_decrypt = new javax.swing.JButton();
        btn_decrypt.setText("Decrypt");
        btn_decrypt.addActionListener(this::btn_decryptActionPerformed);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Bấm Generate Keys để bắt đầu.");

        scroll_plaintext.setViewportView(txt_plaintext);
        scroll_ciphertext.setViewportView(txt_ciphertext);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("RSA Cipher");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_title, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_subtitle, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_bits, 109, 109, 109)
                        .addGap(12)
                        .addComponent(cbo_bits, 85, 85, 85)
                        .addGap(12)
                        .addComponent(btn_generate, 138, 138, 138)
                        .addGap(12)
                        .addComponent(lbl_keyinfo, 375, 375, 375)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_plaintext, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(scroll_plaintext, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_ciphertext, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(scroll_ciphertext, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(btn_encrypt, 112, 112, 112)
                        .addGap(12)
                        .addComponent(btn_decrypt, 112, 112, 112)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_status, 450, 760, Short.MAX_VALUE)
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
                            .addComponent(lbl_bits, 20, 20, 20)
                            .addComponent(cbo_bits, 32, 32, 32)
                            .addComponent(btn_generate, 34, 34, 34)
                            .addComponent(lbl_keyinfo, 29, 29, 29))
                .addGap(9)
                .addComponent(lbl_plaintext, 20, 20, 20)
                .addGap(3)
                .addComponent(scroll_plaintext, 75, 75, 75)
                .addGap(9)
                .addComponent(lbl_ciphertext, 20, 20, 20)
                .addGap(3)
                .addComponent(scroll_ciphertext, 110, 110, 110)
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(btn_encrypt, 34, 34, 34)
                            .addComponent(btn_decrypt, 34, 34, 34))
                .addGap(7)
                .addComponent(lbl_status, 29, 29, 29)
                .addGap(20)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_generateActionPerformed(java.awt.event.ActionEvent event) {
        int bits = Integer.parseInt((String) cbo_bits.getSelectedItem());
        crypto.generate(bits, keys -> {
            lbl_keyinfo.setText("RSA " + bits + " bit  ·  Giới hạn "
                    + RSACipher.maxPlaintextBytes(keys.getPublic()) + " byte");
            lastPlaintext = null;
            lastCiphertext = null;
        });
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent event) {
        String plaintext = txt_plaintext.getText();
        crypto.perform(HistoryDao.Operation.ENCRYPT, plaintext, "", result -> {
            txt_ciphertext.setText(result.value());
            txt_ciphertext.setCaretPosition(0);
            String feedback = result.message();
            if (result.success()) {
                if (plaintext.equals(lastPlaintext) && !result.value().equals(lastCiphertext)) {
                    feedback = feedback + "  Bản mã khác lần trước.";
                }
                lastPlaintext = plaintext;
                lastCiphertext = result.value();
            }
            ui.message(feedback, result.success());
        });
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent event) {
        crypto.decrypt(txt_ciphertext, txt_plaintext);
    }

    public static void main(String[] args) {
        LabUi.show(frm_RSA::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_subtitle;
    private javax.swing.JLabel lbl_bits;
    private javax.swing.JComboBox<String> cbo_bits;
    private javax.swing.JButton btn_generate;
    private javax.swing.JLabel lbl_keyinfo;
    private javax.swing.JLabel lbl_plaintext;
    private javax.swing.JScrollPane scroll_plaintext;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JLabel lbl_ciphertext;
    private javax.swing.JScrollPane scroll_ciphertext;
    private javax.swing.JTextArea txt_ciphertext;
    private javax.swing.JButton btn_encrypt;
    private javax.swing.JButton btn_decrypt;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
