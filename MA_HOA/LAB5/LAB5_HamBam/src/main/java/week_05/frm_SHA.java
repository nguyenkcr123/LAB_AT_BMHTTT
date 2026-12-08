package week_05;

public class frm_SHA extends javax.swing.JFrame {
    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private record Result(String sha1, String sha256, String sha512, String history) {
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_shaActionPerformed
        String text = txt_plaintext.getText();
        DbConfig config = DbConfig.active();
        LabUi.run(this, lbl_status, () -> {
            String sha1 = SHAUtil.sha1(text);
            String sha256 = SHAUtil.sha256(text);
            String sha512 = SHAUtil.sha512(text);
            String history = HistoryDao.saveDigests(config,
                    new HistoryDao.Digest("SHA-1", "TEXT", null, sha1),
                    new HistoryDao.Digest("SHA-256", "TEXT", null, sha256),
                    new HistoryDao.Digest("SHA-512", "TEXT", null, sha512));
            return new Result(sha1, sha256, sha512, history);
        }, result -> {
            txt_sha1.setText(result.sha1());
            txt_sha256.setText(result.sha256());
            txt_sha512.setText(result.sha512());
            LabUi.status(lbl_status, result.history());
        }, btn_sha, txt_plaintext);
    }//GEN-LAST:event_btn_shaActionPerformed

    public static void main(String[] args) {
        LabUi.launch(frm_SHA::new);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_note = new javax.swing.JLabel();
        lbl_input = new javax.swing.JLabel();
        txt_plaintext = new javax.swing.JTextArea();
        scroll_txt_plaintext = new javax.swing.JScrollPane();
        btn_sha = new javax.swing.JButton();
        lbl_sha1 = new javax.swing.JLabel();
        txt_sha1 = new javax.swing.JTextField();
        lbl_sha256 = new javax.swing.JLabel();
        txt_sha256 = new javax.swing.JTextField();
        lbl_sha512 = new javax.swing.JLabel();
        txt_sha512 = new javax.swing.JTextArea();
        scroll_txt_sha512 = new javax.swing.JScrollPane();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LAB 5.2 | SHA");

        lbl_title.setText("Các hàm băm SHA");
        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 25));
        lbl_title.setForeground(new java.awt.Color(0x17345a));
        lbl_note.setText("SHA-1 đã có va chạm thực nghiệm. SHA-256 và SHA-512 thuộc họ SHA-2.");
        lbl_note.setForeground(new java.awt.Color(0x4c6078));
        lbl_input.setText("Văn bản UTF-8");
        txt_plaintext.setRows(5);
        txt_plaintext.setLineWrap(true);
        scroll_txt_plaintext.setViewportView(txt_plaintext);
        btn_sha.setText("Tính SHA");
        btn_sha.addActionListener(this::btn_shaActionPerformed);
        lbl_sha1.setText("SHA-1 (160 bit)");
        txt_sha1.setEditable(false);
        txt_sha1.setFont(new java.awt.Font("Monospaced", 0, 13));
        lbl_sha256.setText("SHA-256 (256 bit)");
        txt_sha256.setEditable(false);
        txt_sha256.setFont(new java.awt.Font("Monospaced", 0, 13));
        lbl_sha512.setText("SHA-512 (512 bit)");
        txt_sha512.setEditable(false);
        txt_sha512.setRows(2);
        txt_sha512.setLineWrap(true);
        txt_sha512.setFont(new java.awt.Font("Monospaced", 0, 13));
        scroll_txt_sha512.setViewportView(txt_sha512);
        lbl_status.setText("Nhập văn bản để tính đồng thời cả ba giá trị băm.");
        lbl_status.setForeground(new java.awt.Color(0x4c6078));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_title, 72, 780, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_note, 72, 780, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_input, 120, 120, 120)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(scroll_txt_plaintext, 72, 780, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_sha, 125, 125, 125)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_sha1, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_sha1, 72, 645, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_sha256, 125, 125, 125)
                        .addGap(10)
                        .addComponent(txt_sha256, 72, 645, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_sha512, 125, 125, 125)
                        .addGap(10)
                        .addComponent(scroll_txt_sha512, 72, 645, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_status, 72, 780, 32767)
                        .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(15)
                        .addComponent(lbl_title, 39, 39, 39)
                        .addGap(6)
                        .addComponent(lbl_note, 23, 23, 23)
                        .addGap(6)
                        .addComponent(lbl_input, 26, 26, 26)
                        .addGap(6)
                        .addComponent(scroll_txt_plaintext, 65, 115, 32767)
                        .addGap(6)
                        .addComponent(btn_sha, 33, 33, 33)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_sha1, 26, 26, 26)
                                .addComponent(txt_sha1, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_sha256, 26, 26, 26)
                                .addComponent(txt_sha256, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_sha512, 26, 26, 26)
                                .addComponent(scroll_txt_sha512, 54, 54, 54))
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
    private javax.swing.JButton btn_sha;
    private javax.swing.JLabel lbl_sha1;
    private javax.swing.JTextField txt_sha1;
    private javax.swing.JLabel lbl_sha256;
    private javax.swing.JTextField txt_sha256;
    private javax.swing.JLabel lbl_sha512;
    private javax.swing.JTextArea txt_sha512;
    private javax.swing.JScrollPane scroll_txt_sha512;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
