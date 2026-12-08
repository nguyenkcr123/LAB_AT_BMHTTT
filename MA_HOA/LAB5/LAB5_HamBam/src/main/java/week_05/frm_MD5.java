package week_05;

public class frm_MD5 extends javax.swing.JFrame {
    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private record Result(String hash, String history) {
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_md5ActionPerformed
        String text = txt_plaintext.getText();
        DbConfig config = DbConfig.active();
        LabUi.run(this, lbl_status, () -> {
            String hash = MD5Util.md5(text);
            return new Result(hash, HistoryDao.saveDigests(config,
                    new HistoryDao.Digest("MD5", "TEXT", null, hash)));
        }, result -> {
            txt_hash.setText(result.hash());
            LabUi.status(lbl_status, result.history());
        }, btn_md5, txt_plaintext);
    }//GEN-LAST:event_btn_md5ActionPerformed

    public static void main(String[] args) {
        LabUi.launch(frm_MD5::new);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_note = new javax.swing.JLabel();
        lbl_input = new javax.swing.JLabel();
        txt_plaintext = new javax.swing.JTextArea();
        scroll_txt_plaintext = new javax.swing.JScrollPane();
        btn_md5 = new javax.swing.JButton();
        lbl_digest = new javax.swing.JLabel();
        txt_hash = new javax.swing.JTextField();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LAB 5.1 | MD5");

        lbl_title.setText("Hàm băm MD5");
        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 25));
        lbl_title.setForeground(new java.awt.Color(0x17345a));
        lbl_note.setText("128 bit · 32 ký tự HEX · MD5 đã bị phá khả năng chống va chạm.");
        lbl_note.setForeground(new java.awt.Color(0x4c6078));
        lbl_input.setText("Văn bản UTF-8");
        txt_plaintext.setRows(6);
        txt_plaintext.setLineWrap(true);
        scroll_txt_plaintext.setViewportView(txt_plaintext);
        btn_md5.setText("Tính MD5");
        btn_md5.addActionListener(this::btn_md5ActionPerformed);
        lbl_digest.setText("MD5");
        txt_hash.setEditable(false);
        txt_hash.setFont(new java.awt.Font("Monospaced", 0, 13));
        lbl_status.setText("Nhập văn bản, ví dụ abc.");
        lbl_status.setForeground(new java.awt.Color(0x4c6078));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_title, 72, 700, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_note, 72, 700, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_input, 120, 120, 120)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(scroll_txt_plaintext, 72, 700, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_md5, 125, 125, 125)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_digest, 65, 65, 65)
                        .addGap(10)
                        .addComponent(txt_hash, 72, 625, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_status, 72, 700, 32767)
                        .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(15)
                        .addComponent(lbl_title, 39, 39, 39)
                        .addGap(6)
                        .addComponent(lbl_note, 23, 23, 23)
                        .addGap(6)
                        .addComponent(lbl_input, 26, 26, 26)
                        .addGap(6)
                        .addComponent(scroll_txt_plaintext, 65, 145, 32767)
                        .addGap(6)
                        .addComponent(btn_md5, 33, 33, 33)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_digest, 26, 26, 26)
                                .addComponent(txt_hash, 33, 33, 33))
                        .addGap(6)
                        .addComponent(lbl_status, 25, 25, 25)
                        .addGap(17)));
        pack();
    }//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_note;
    private javax.swing.JLabel lbl_input;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JScrollPane scroll_txt_plaintext;
    private javax.swing.JButton btn_md5;
    private javax.swing.JLabel lbl_digest;
    private javax.swing.JTextField txt_hash;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
