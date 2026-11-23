package week_03;

public class frm_RSA_AES extends javax.swing.JFrame {
    private final LabUi ui;
    private final CryptoActions crypto;
    private final KeyDialogs keyDialogs;

    public frm_RSA_AES() {
        initComponents();
        ui = new LabUi(this, lbl_status);
        crypto = new CryptoActions(CryptoActions.Mode.HYBRID, ui);
        keyDialogs = new KeyDialogs(this, ui, KeyFiles.Purpose.RSA_AES);
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Hệ mã lai RSA + AES");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));

        lbl_subtitle = new javax.swing.JLabel();
        lbl_subtitle.setText("RSA-OAEP bảo vệ khóa phiên  ·  AES-256-GCM bảo vệ dữ liệu");

        lbl_public = new javax.swing.JLabel();
        lbl_public.setText("Khóa công khai (X.509 / Base64)");

        scroll_public = new javax.swing.JScrollPane();

        txt_public = new javax.swing.JTextArea();
        txt_public.setLineWrap(true);
        txt_public.setEditable(false);
        txt_public.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 14));

        lbl_private = new javax.swing.JLabel();
        lbl_private.setText("Khóa riêng chưa được nạp");

        btn_generate = new javax.swing.JButton();
        btn_generate.setText("Generate Keys");
        btn_generate.addActionListener(this::btn_generateActionPerformed);

        btn_savekeys = new javax.swing.JButton();
        btn_savekeys.setText("Save Keys");
        btn_savekeys.addActionListener(this::btn_savekeysActionPerformed);

        btn_loadkeys = new javax.swing.JButton();
        btn_loadkeys.setText("Load Keys");
        btn_loadkeys.addActionListener(this::btn_loadkeysActionPerformed);

        lbl_plaintext = new javax.swing.JLabel();
        lbl_plaintext.setText("Bản rõ (UTF-8)");

        btn_sample = new javax.swing.JButton();
        btn_sample.setText("Nạp mẫu > 1.000 ký tự");
        btn_sample.addActionListener(this::btn_sampleActionPerformed);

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

        btn_tamper = new javax.swing.JButton();
        btn_tamper.setText("Sửa bản mã");
        btn_tamper.addActionListener(this::btn_tamperActionPerformed);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Bấm Generate Keys hoặc Load Keys để bắt đầu.");

        scroll_public.setViewportView(txt_public);
        scroll_plaintext.setViewportView(txt_plaintext);
        scroll_ciphertext.setViewportView(txt_ciphertext);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("RSA + AES");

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
                        .addComponent(lbl_public, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(scroll_public, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_private, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(btn_generate, 138, 138, 138)
                        .addGap(12)
                        .addComponent(btn_savekeys, 116, 116, 116)
                        .addGap(12)
                        .addComponent(btn_loadkeys, 116, 116, 116)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_plaintext, 190, 190, 190)
                        .addGap(12)
                        .addComponent(btn_sample, 185, 185, 185)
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
                        .addGap(12)
                        .addComponent(btn_tamper, 138, 138, 138)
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
                .addComponent(lbl_public, 20, 20, 20)
                .addGap(3)
                .addComponent(scroll_public, 53, 53, 53)
                .addGap(9)
                .addComponent(lbl_private, 21, 21, 21)
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(btn_generate, 34, 34, 34)
                            .addComponent(btn_savekeys, 34, 34, 34)
                            .addComponent(btn_loadkeys, 34, 34, 34))
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(lbl_plaintext, 20, 20, 20)
                            .addComponent(btn_sample, 34, 34, 34))
                .addGap(3)
                .addComponent(scroll_plaintext, 104, 104, 104)
                .addGap(9)
                .addComponent(lbl_ciphertext, 20, 20, 20)
                .addGap(3)
                .addComponent(scroll_ciphertext, 104, 104, 104)
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(btn_encrypt, 34, 34, 34)
                            .addComponent(btn_decrypt, 34, 34, 34)
                            .addComponent(btn_tamper, 34, 34, 34))
                .addGap(7)
                .addComponent(lbl_status, 29, 29, 29)
                .addGap(20)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_generateActionPerformed(java.awt.event.ActionEvent event) {
        crypto.generate(2048, this::showKeys);
    }

    private void btn_savekeysActionPerformed(java.awt.event.ActionEvent event) {
        keyDialogs.save(crypto.keys());
    }

    private void btn_loadkeysActionPerformed(java.awt.event.ActionEvent event) {
        keyDialogs.load(keys -> crypto.replaceKeys(keys, this::showKeys));
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent event) {
        crypto.encrypt(txt_plaintext, txt_ciphertext);
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent event) {
        crypto.decrypt(txt_ciphertext, txt_plaintext);
    }

    private void btn_sampleActionPerformed(java.awt.event.ActionEvent event) {
        txt_plaintext.setText(("Mật mã lai bảo vệ văn bản bằng AES-256-GCM. RSA-OAEP bảo vệ khóa AES của phiên.\n").repeat(16));
        txt_plaintext.setCaretPosition(0);
        ui.message("Đã nạp mẫu " + txt_plaintext.getText().length() + " ký tự.", true);
    }

    private void btn_tamperActionPerformed(java.awt.event.ActionEvent event) {
        try {
            txt_ciphertext.setText(RSA_AES_Cipher.tamper(txt_ciphertext.getText()));
            txt_ciphertext.setCaretPosition(0);
            ui.message("Đã đổi một bit của thẻ GCM. Bấm Decrypt để kiểm tra.", true);
        } catch (IllegalArgumentException ex) {
            ui.message(LabUi.error(ex), false);
        }
    }

    private void showKeys(java.security.KeyPair keys) {
        CryptoActions.showKeys(keys, txt_public, lbl_private);
    }

    public static void main(String[] args) {
        LabUi.show(frm_RSA_AES::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_subtitle;
    private javax.swing.JLabel lbl_public;
    private javax.swing.JScrollPane scroll_public;
    private javax.swing.JTextArea txt_public;
    private javax.swing.JLabel lbl_private;
    private javax.swing.JButton btn_generate;
    private javax.swing.JButton btn_savekeys;
    private javax.swing.JButton btn_loadkeys;
    private javax.swing.JLabel lbl_plaintext;
    private javax.swing.JButton btn_sample;
    private javax.swing.JScrollPane scroll_plaintext;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JLabel lbl_ciphertext;
    private javax.swing.JScrollPane scroll_ciphertext;
    private javax.swing.JTextArea txt_ciphertext;
    private javax.swing.JButton btn_encrypt;
    private javax.swing.JButton btn_decrypt;
    private javax.swing.JButton btn_tamper;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
