package week_03;

public class frm_ECC_Signature extends javax.swing.JFrame {
    private final LabUi ui;
    private final CryptoActions crypto;
    private final KeyDialogs keyDialogs;

    public frm_ECC_Signature() {
        initComponents();
        ui = new LabUi(this, lbl_status);
        crypto = new CryptoActions(CryptoActions.Mode.ECDSA, ui);
        keyDialogs = new KeyDialogs(this, ui, KeyFiles.Purpose.ECDSA);
        resetResultOnEdit(txt_message);
        resetResultOnEdit(txt_signature);
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Chữ ký số ECDSA");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));

        lbl_subtitle = new javax.swing.JLabel();
        lbl_subtitle.setText("P-256  ·  SHA256withECDSA");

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

        lbl_message = new javax.swing.JLabel();
        lbl_message.setText("Thông điệp (UTF-8)");

        scroll_message = new javax.swing.JScrollPane();

        txt_message = new javax.swing.JTextArea();
        txt_message.setLineWrap(true);
        txt_message.setWrapStyleWord(true);
        txt_message.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        lbl_signature = new javax.swing.JLabel();
        lbl_signature.setText("Chữ ký (Base64)");

        scroll_signature = new javax.swing.JScrollPane();

        txt_signature = new javax.swing.JTextArea();
        txt_signature.setLineWrap(true);
        txt_signature.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 14));

        btn_sign = new javax.swing.JButton();
        btn_sign.setText("Sign");
        btn_sign.addActionListener(this::btn_signActionPerformed);

        btn_verify = new javax.swing.JButton();
        btn_verify.setText("Verify");
        btn_verify.addActionListener(this::btn_verifyActionPerformed);

        lbl_result = new javax.swing.JLabel();
        lbl_result.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 21));

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Bấm Generate Keys hoặc Load Keys để bắt đầu.");

        scroll_public.setViewportView(txt_public);
        scroll_message.setViewportView(txt_message);
        scroll_signature.setViewportView(txt_signature);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("ECDSA Signature");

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
                        .addComponent(lbl_message, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(scroll_message, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_signature, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(scroll_signature, 450, 760, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(btn_sign, 112, 112, 112)
                        .addGap(12)
                        .addComponent(btn_verify, 112, 112, 112)
                        .addGap(12)
                        .addComponent(lbl_result, 500, 500, 500)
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
                .addComponent(lbl_message, 20, 20, 20)
                .addGap(3)
                .addComponent(scroll_message, 60, 60, 60)
                .addGap(9)
                .addComponent(lbl_signature, 20, 20, 20)
                .addGap(3)
                .addComponent(scroll_signature, 60, 60, 60)
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(btn_sign, 34, 34, 34)
                            .addComponent(btn_verify, 34, 34, 34)
                            .addComponent(lbl_result, 34, 34, 34))
                .addGap(7)
                .addComponent(lbl_status, 29, 29, 29)
                .addGap(20)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_generateActionPerformed(java.awt.event.ActionEvent event) {
        crypto.generate(0, this::showKeys);
    }

    private void btn_savekeysActionPerformed(java.awt.event.ActionEvent event) {
        keyDialogs.save(crypto.keys());
    }

    private void btn_loadkeysActionPerformed(java.awt.event.ActionEvent event) {
        keyDialogs.load(keys -> crypto.replaceKeys(keys, this::showKeys));
    }

    private void btn_signActionPerformed(java.awt.event.ActionEvent event) {
        lbl_result.setText("");
        crypto.perform(HistoryDao.Operation.SIGN, txt_message.getText(), "", result -> {
            txt_signature.setText(result.value());
            txt_signature.setCaretPosition(0);
            ui.message(result.message(), result.success());
        });
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent event) {
        lbl_result.setText("");
        String message = txt_message.getText();
        String signature = txt_signature.getText();
        crypto.perform(HistoryDao.Operation.VERIFY, message, signature, result -> {
            if (message.equals(txt_message.getText()) && signature.equals(txt_signature.getText())) {
                lbl_result.setText(result.success() ? "VALID" : "INVALID");
                lbl_result.setForeground(LabUi.resultColor(result.success()));
                ui.message(result.message(), result.success());
            } else {
                ui.message("Dữ liệu đã thay đổi khi xác minh. Hãy bấm Verify lại.", false);
            }
        });
    }

    private void showKeys(java.security.KeyPair keys) {
        CryptoActions.showKeys(keys, txt_public, lbl_private);
        lbl_result.setText("");
    }

    private void resetResultOnEdit(javax.swing.JTextArea area) {
        area.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent event) {
                lbl_result.setText("");
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent event) {
                lbl_result.setText("");
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent event) {
                lbl_result.setText("");
            }
        });
    }

    public static void main(String[] args) {
        LabUi.show(frm_ECC_Signature::new);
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
    private javax.swing.JLabel lbl_message;
    private javax.swing.JScrollPane scroll_message;
    private javax.swing.JTextArea txt_message;
    private javax.swing.JLabel lbl_signature;
    private javax.swing.JScrollPane scroll_signature;
    private javax.swing.JTextArea txt_signature;
    private javax.swing.JButton btn_sign;
    private javax.swing.JButton btn_verify;
    private javax.swing.JLabel lbl_result;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
