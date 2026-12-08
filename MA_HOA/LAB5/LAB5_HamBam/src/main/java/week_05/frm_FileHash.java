package week_05;

import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JOptionPane;

public class frm_FileHash extends javax.swing.JFrame {
    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private record Result(String hash, String history) {
    }

    private Path selectedFile() {
        if (txt_path.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một tệp trước.");
            return null;
        }
        return Path.of(txt_path.getText());
    }

    private void btn_chooseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_chooseActionPerformed
        Path file = FileTextIO.chooseFile(this, null);
        if (file != null) {
            txt_path.setText(file.toAbsolutePath().toString());
            txt_hash.setText("");
            txt_expected.setText("");
            lbl_result.setText(" ");
            LabUi.status(lbl_status, "Đã chọn " + file.getFileName() + ".");
        }
    }//GEN-LAST:event_btn_chooseActionPerformed

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_hashActionPerformed
        Path file = selectedFile();
        if (file == null) {
            return;
        }
        lbl_result.setText(" ");
        txt_expected.setText("");
        txt_hash.setText("");
        DbConfig config = DbConfig.active();
        LabUi.run(this, lbl_status, () -> {
            String hash = FileHashUtil.sha256(file);
            String history = HistoryDao.saveDigests(config,
                    new HistoryDao.Digest("SHA-256", "FILE", file.getFileName().toString(), hash));
            return new Result(hash, history);
        }, result -> {
            txt_hash.setText(result.hash());
            LabUi.status(lbl_status, result.history());
        }, btn_choose, btn_hash, btn_save, btn_verify);
    }//GEN-LAST:event_btn_hashActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        Path file = selectedFile();
        if (file == null) {
            return;
        }
        Path sidecar = FileHashUtil.sidecar(file);
        boolean overwrite = Files.exists(sidecar);
        if (overwrite && !FileTextIO.confirmOverwrite(this, sidecar)) {
            return;
        }
        lbl_result.setText(" ");
        txt_expected.setText("");
        LabUi.run(this, lbl_status, () -> FileHashUtil.saveHash(file, overwrite),
                saved -> LabUi.status(lbl_status, "Đã lưu " + saved.getFileName() + "."),
                btn_choose, btn_hash, btn_save, btn_verify);
    }//GEN-LAST:event_btn_saveActionPerformed

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_verifyActionPerformed
        Path file = selectedFile();
        if (file == null) {
            return;
        }
        lbl_result.setText(" ");
        txt_expected.setText("");
        txt_hash.setText("");
        LabUi.run(this, lbl_status, () -> FileHashUtil.verify(file), result -> {
            txt_hash.setText(result.actual());
            txt_expected.setText(result.expected());
            LabUi.verdict(lbl_result, result.matches(), "MATCH", "MISMATCH");
            LabUi.status(lbl_status, result.matches() ? "Giá trị băm khớp với bản đã lưu."
                    : "Giá trị băm khác bản đã lưu.");
        }, btn_choose, btn_hash, btn_save, btn_verify);
    }//GEN-LAST:event_btn_verifyActionPerformed

    public static void main(String[] args) {
        LabUi.launch(frm_FileHash::new);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_note = new javax.swing.JLabel();
        lbl_path = new javax.swing.JLabel();
        txt_path = new javax.swing.JTextField();
        btn_choose = new javax.swing.JButton();
        btn_hash = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        btn_verify = new javax.swing.JButton();
        lbl_current = new javax.swing.JLabel();
        txt_hash = new javax.swing.JTextField();
        lbl_expected = new javax.swing.JLabel();
        txt_expected = new javax.swing.JTextField();
        lbl_result = new javax.swing.JLabel();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LAB 5.3 | Toàn vẹn tệp");

        lbl_title.setText("Kiểm tra tính toàn vẹn của tệp");
        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 25));
        lbl_title.setForeground(new java.awt.Color(0x17345a));
        lbl_note.setText("SHA-256 · So sánh giá trị băm hiện tại với bản ghi trong tệp .sha256.");
        lbl_note.setForeground(new java.awt.Color(0x4c6078));
        lbl_path.setText("Tệp dữ liệu");
        txt_path.setEditable(false);
        btn_choose.setText("Chọn tệp…");
        btn_choose.addActionListener(this::btn_chooseActionPerformed);
        btn_hash.setText("Tính SHA-256");
        btn_hash.addActionListener(this::btn_hashActionPerformed);
        btn_save.setText("Lưu .sha256");
        btn_save.addActionListener(this::btn_saveActionPerformed);
        btn_verify.setText("Kiểm tra");
        btn_verify.addActionListener(this::btn_verifyActionPerformed);
        lbl_current.setText("SHA-256 hiện tại");
        txt_hash.setEditable(false);
        txt_hash.setFont(new java.awt.Font("Monospaced", 0, 13));
        lbl_expected.setText("SHA-256 đã lưu");
        txt_expected.setEditable(false);
        txt_expected.setFont(new java.awt.Font("Monospaced", 0, 13));
        lbl_result.setText(" ");
        lbl_result.setFont(new java.awt.Font("Segoe UI", 1, 19));
        lbl_status.setText("Chọn tệp để bắt đầu.");
        lbl_status.setForeground(new java.awt.Color(0x4c6078));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_title, 72, 730, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_note, 72, 730, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_path, 120, 120, 120)
                        .addGap(10)
                        .addComponent(txt_path, 72, 475, 32767)
                        .addGap(10)
                        .addComponent(btn_choose, 115, 115, 115)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_hash, 133, 133, 133)
                        .addGap(10)
                        .addComponent(btn_save, 133, 133, 133)
                        .addGap(10)
                        .addComponent(btn_verify, 133, 133, 133)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_current, 120, 120, 120)
                        .addGap(10)
                        .addComponent(txt_hash, 72, 600, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_expected, 120, 120, 120)
                        .addGap(10)
                        .addComponent(txt_expected, 72, 600, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_result, 72, 730, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_status, 72, 730, 32767)
                        .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(15)
                        .addComponent(lbl_title, 39, 39, 39)
                        .addGap(6)
                        .addComponent(lbl_note, 23, 23, 23)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_path, 26, 26, 26)
                                .addComponent(txt_path, 33, 33, 33)
                                .addComponent(btn_choose, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(btn_hash, 33, 33, 33)
                                .addComponent(btn_save, 33, 33, 33)
                                .addComponent(btn_verify, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_current, 26, 26, 26)
                                .addComponent(txt_hash, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_expected, 26, 26, 26)
                                .addComponent(txt_expected, 33, 33, 33))
                        .addGap(6)
                        .addComponent(lbl_result, 29, 29, 29)
                        .addGap(6)
                        .addComponent(lbl_status, 25, 25, 25)
                        .addGap(17)));
        pack();
    }//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_note;
    private javax.swing.JLabel lbl_path;
    private javax.swing.JTextField txt_path;
    private javax.swing.JButton btn_choose;
    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_verify;
    private javax.swing.JLabel lbl_current;
    private javax.swing.JTextField txt_hash;
    private javax.swing.JLabel lbl_expected;
    private javax.swing.JTextField txt_expected;
    private javax.swing.JLabel lbl_result;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
