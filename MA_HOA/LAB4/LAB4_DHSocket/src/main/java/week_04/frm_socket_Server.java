package week_04;

public class frm_socket_Server extends javax.swing.JFrame {

    private LabUi ui;
    private ServerWorker server;

    private void append(String line) {
        LabUi.append(txt_log, line);
    }

    private void stop() {
        ServerWorker active = server;
        server = null;
        if (active == null) {
            return;
        }
        try {
            active.close();
        } catch (java.io.IOException ex) {
            ui.message(LabUi.error(ex), false);
            return;
        } finally {
            txt_port.setEditable(true);
            btn_start.setEnabled(true);
            btn_stop.setEnabled(false);
        }
        append("Server đã dừng.");
        ui.message("Server đã dừng.", true);
        new Thread(() -> {
            String warning = HistoryDao.record("Server", "STOP", true);
            if (!warning.isEmpty()) {
                javax.swing.SwingUtilities.invokeLater(() -> append(warning.strip()));
            }
        }, "lab4-server-stop").start();
    }

    public frm_socket_Server() {
        initComponents();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        ui = new LabUi(this, lbl_status);
        btn_stop.setEnabled(false);
        LabUi.onClose(this, this::stop);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("TCP Socket Server");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));

        lbl_port = new javax.swing.JLabel();
        lbl_port.setText("Cổng");

        txt_port = new javax.swing.JTextField();
        txt_port.setText("12345");

        btn_start = new javax.swing.JButton();
        btn_start.setText("Start");
        btn_start.addActionListener(this::btn_startActionPerformed);

        btn_stop = new javax.swing.JButton();
        btn_stop.setText("Stop");
        btn_stop.addActionListener(this::btn_stopActionPerformed);

        lbl_log = new javax.swing.JLabel();
        lbl_log.setText("Nhật ký nhận và giải mã thông điệp");

        txt_log = new javax.swing.JTextArea();
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        txt_log_scroll = new javax.swing.JScrollPane(txt_log);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Server chưa chạy.");

        setTitle("TCP Socket Server | DH và AES-GCM");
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
                    .addComponent(lbl_port, 55, 55, 55)
                    .addGap(10)
                    .addComponent(txt_port, 105, 105, 105)
                    .addGap(10)
                    .addComponent(btn_start, 125, 125, 125)
                    .addGap(10)
                    .addComponent(btn_stop, 125, 125, 125)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_log, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(txt_log_scroll, 420, 650, Short.MAX_VALUE)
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
                    .addComponent(lbl_port, 24, 24, 24)
                    .addComponent(txt_port, 30, 30, 30)
                    .addComponent(btn_start, 34, 34, 34)
                    .addComponent(btn_stop, 34, 34, 34))
                .addGap(8)
                .addComponent(lbl_log, 24, 24, 24)
                .addGap(8)
                .addComponent(txt_log_scroll, 75, 310, Short.MAX_VALUE)
                .addGap(8)
                .addComponent(lbl_status, 24, 24, 24)
                .addGap(18)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_startActionPerformed(java.awt.event.ActionEvent event) {
        try {
            ServerWorker active = new ServerWorker(SocketProtocol.parsePort(txt_port.getText()));
            server = active;
            txt_port.setEditable(false);
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            ui.message("Server đang chạy.", true);
            Thread worker = new Thread(() -> {
                String warning = HistoryDao.record("Server", "START", true);
                active.serve(line -> javax.swing.SwingUtilities.invokeLater(() -> {
                    if (server == active) {
                        append(line);
                    }
                }));
                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (server == active) {
                        stop();
                    }
                });
                if (!warning.isEmpty()) {
                    javax.swing.SwingUtilities.invokeLater(() -> append(warning.strip()));
                }
            }, "lab4-server");
            worker.setDaemon(true);
            worker.start();
        } catch (Exception ex) {
            ui.message(LabUi.error(ex), false);
        }
    }

    private void btn_stopActionPerformed(java.awt.event.ActionEvent event) {
        stop();
    }

    public static void main(String[] args) {
        LabUi.show(frm_socket_Server::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_port;
    private javax.swing.JTextField txt_port;
    private javax.swing.JButton btn_start;
    private javax.swing.JButton btn_stop;
    private javax.swing.JLabel lbl_log;
    private javax.swing.JTextArea txt_log;
    private javax.swing.JScrollPane txt_log_scroll;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
