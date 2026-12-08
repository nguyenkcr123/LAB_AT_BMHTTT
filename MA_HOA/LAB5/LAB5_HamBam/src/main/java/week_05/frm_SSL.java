package week_05;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.cert.X509Certificate;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class frm_SSL extends javax.swing.JFrame {
    private static final FileNameExtensionFilter CERT_FILES =
            new FileNameExtensionFilter("Chứng chỉ X.509 (*.pem, *.crt, *.cer)", "pem", "crt", "cer");

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private record Result(String details, String pem, String status) {
    }

    private void display(Result result) {
        txt_info.setText(result.details());
        txt_info.setCaretPosition(0);
        txt_certificate.setText(result.pem());
        txt_certificate.setCaretPosition(0);
        LabUi.status(lbl_status, result.status());
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_generateActionPerformed
        String cn = txt_cn.getText();
        String o = txt_o.getText();
        String ou = txt_ou.getText();
        String l = txt_l.getText();
        String st = txt_st.getText();
        String c = txt_c.getText();
        DbConfig config = DbConfig.active();
        LabUi.run(this, lbl_status, () -> {
            X509Certificate cert = SSLUtil.generate(cn, o, ou, l, st, c);
            return new Result(SSLUtil.describe(cert), SSLUtil.toPem(cert),
                    "Chữ ký và thời hạn hợp lệ. " + HistoryDao.saveCertificate(config, cert));
        }, this::display, btn_generate, btn_open, btn_save, txt_cn, txt_o, txt_ou, txt_l, txt_st, txt_c);
    }//GEN-LAST:event_btn_generateActionPerformed

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_openActionPerformed
        Path file = FileTextIO.chooseFile(this, CERT_FILES);
        if (file == null) {
            return;
        }
        LabUi.run(this, lbl_status, () -> {
            X509Certificate cert = SSLUtil.load(file);
            SSLUtil.verify(cert);
            return new Result(SSLUtil.describe(cert), SSLUtil.toPem(cert), "Chữ ký tự ký và thời hạn hợp lệ.");
        }, this::display, btn_generate, btn_open, btn_save);
    }//GEN-LAST:event_btn_openActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        String pem = txt_certificate.getText();
        if (pem.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy tạo hoặc mở một chứng chỉ trước.");
            return;
        }
        Path file = FileTextIO.chooseDestination(this, "lab5_certificate.pem", CERT_FILES);
        if (file != null) {
            LabUi.run(this, lbl_status, () -> Files.writeString(file, pem),
                    saved -> LabUi.status(lbl_status, "Đã lưu " + saved.getFileName() + "."),
                    btn_generate, btn_open, btn_save);
        }
    }//GEN-LAST:event_btn_saveActionPerformed

    public static void main(String[] args) {
        LabUi.launch(frm_SSL::new);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_note = new javax.swing.JLabel();
        lbl_cn = new javax.swing.JLabel();
        txt_cn = new javax.swing.JTextField();
        lbl_o = new javax.swing.JLabel();
        txt_o = new javax.swing.JTextField();
        lbl_ou = new javax.swing.JLabel();
        txt_ou = new javax.swing.JTextField();
        lbl_l = new javax.swing.JLabel();
        txt_l = new javax.swing.JTextField();
        lbl_st = new javax.swing.JLabel();
        txt_st = new javax.swing.JTextField();
        lbl_c = new javax.swing.JLabel();
        txt_c = new javax.swing.JTextField();
        btn_generate = new javax.swing.JButton();
        btn_open = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        lbl_info = new javax.swing.JLabel();
        txt_info = new javax.swing.JTextArea();
        scroll_txt_info = new javax.swing.JScrollPane();
        lbl_pem = new javax.swing.JLabel();
        txt_certificate = new javax.swing.JTextArea();
        scroll_txt_certificate = new javax.swing.JScrollPane();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LAB 5.4 | Chứng chỉ X.509");

        lbl_title.setText("Chứng chỉ X.509 tự ký");
        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 25));
        lbl_title.setForeground(new java.awt.Color(0x17345a));
        lbl_note.setText("RSA 2048 bit · SHA256withRSA · Hiệu lực 365 ngày");
        lbl_note.setForeground(new java.awt.Color(0x4c6078));
        lbl_cn.setText("CN");
        txt_cn.setText("lab5.local");
        lbl_o.setText("O");
        txt_o.setText("Trường Đại học");
        lbl_ou.setText("OU");
        txt_ou.setText("Khoa CNTT");
        lbl_l.setText("L");
        txt_l.setText("Hồ Chí Minh");
        lbl_st.setText("ST");
        txt_st.setText("Hồ Chí Minh");
        lbl_c.setText("C");
        txt_c.setText("VN");
        btn_generate.setText("Tạo chứng chỉ");
        btn_generate.addActionListener(this::btn_generateActionPerformed);
        btn_open.setText("Mở và kiểm tra…");
        btn_open.addActionListener(this::btn_openActionPerformed);
        btn_save.setText("Lưu PEM…");
        btn_save.addActionListener(this::btn_saveActionPerformed);
        lbl_info.setText("Thông tin và vân tay chứng chỉ");
        lbl_info.setFont(new java.awt.Font("Segoe UI", 1, 14));
        txt_info.setEditable(false);
        txt_info.setRows(8);
        txt_info.setLineWrap(true);
        txt_info.setFont(new java.awt.Font("Monospaced", 0, 13));
        scroll_txt_info.setViewportView(txt_info);
        lbl_pem.setText("Nội dung PEM");
        lbl_pem.setFont(new java.awt.Font("Segoe UI", 1, 14));
        txt_certificate.setEditable(false);
        txt_certificate.setRows(5);
        txt_certificate.setLineWrap(true);
        txt_certificate.setFont(new java.awt.Font("Monospaced", 0, 13));
        scroll_txt_certificate.setViewportView(txt_certificate);
        lbl_status.setText("Tạo chứng chỉ mới hoặc mở tệp PEM / CRT để xác minh.");
        lbl_status.setForeground(new java.awt.Color(0x4c6078));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_title, 72, 900, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_note, 72, 900, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_cn, 38, 38, 38)
                        .addGap(10)
                        .addComponent(txt_cn, 72, 397, 32767)
                        .addGap(10)
                        .addComponent(lbl_o, 38, 38, 38)
                        .addGap(10)
                        .addComponent(txt_o, 72, 397, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_ou, 38, 38, 38)
                        .addGap(10)
                        .addComponent(txt_ou, 72, 397, 32767)
                        .addGap(10)
                        .addComponent(lbl_l, 38, 38, 38)
                        .addGap(10)
                        .addComponent(txt_l, 72, 397, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_st, 38, 38, 38)
                        .addGap(10)
                        .addComponent(txt_st, 72, 397, 32767)
                        .addGap(10)
                        .addComponent(lbl_c, 38, 38, 38)
                        .addGap(10)
                        .addComponent(txt_c, 72, 397, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(btn_generate, 142, 142, 142)
                        .addGap(10)
                        .addComponent(btn_open, 153, 153, 153)
                        .addGap(10)
                        .addComponent(btn_save, 120, 120, 120)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_info, 72, 900, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(scroll_txt_info, 72, 900, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_pem, 72, 900, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(scroll_txt_certificate, 72, 900, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_status, 72, 900, 32767)
                        .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(15)
                        .addComponent(lbl_title, 39, 39, 39)
                        .addGap(6)
                        .addComponent(lbl_note, 23, 23, 23)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_cn, 26, 26, 26)
                                .addComponent(txt_cn, 33, 33, 33)
                                .addComponent(lbl_o, 26, 26, 26)
                                .addComponent(txt_o, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_ou, 26, 26, 26)
                                .addComponent(txt_ou, 33, 33, 33)
                                .addComponent(lbl_l, 26, 26, 26)
                                .addComponent(txt_l, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_st, 26, 26, 26)
                                .addComponent(txt_st, 33, 33, 33)
                                .addComponent(lbl_c, 26, 26, 26)
                                .addComponent(txt_c, 33, 33, 33))
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(btn_generate, 33, 33, 33)
                                .addComponent(btn_open, 33, 33, 33)
                                .addComponent(btn_save, 33, 33, 33))
                        .addGap(6)
                        .addComponent(lbl_info, 24, 24, 24)
                        .addGap(6)
                        .addComponent(scroll_txt_info, 65, 150, 32767)
                        .addGap(6)
                        .addComponent(lbl_pem, 24, 24, 24)
                        .addGap(6)
                        .addComponent(scroll_txt_certificate, 65, 94, 32767)
                        .addGap(6)
                        .addComponent(lbl_status, 25, 25, 25)
                        .addGap(17)));
        pack();
    }//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_note;
    private javax.swing.JLabel lbl_cn;
    private javax.swing.JTextField txt_cn;
    private javax.swing.JLabel lbl_o;
    private javax.swing.JTextField txt_o;
    private javax.swing.JLabel lbl_ou;
    private javax.swing.JTextField txt_ou;
    private javax.swing.JLabel lbl_l;
    private javax.swing.JTextField txt_l;
    private javax.swing.JLabel lbl_st;
    private javax.swing.JTextField txt_st;
    private javax.swing.JLabel lbl_c;
    private javax.swing.JTextField txt_c;
    private javax.swing.JButton btn_generate;
    private javax.swing.JButton btn_open;
    private javax.swing.JButton btn_save;
    private javax.swing.JLabel lbl_info;
    private javax.swing.JTextArea txt_info;
    private javax.swing.JScrollPane scroll_txt_info;
    private javax.swing.JLabel lbl_pem;
    private javax.swing.JTextArea txt_certificate;
    private javax.swing.JScrollPane scroll_txt_certificate;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
