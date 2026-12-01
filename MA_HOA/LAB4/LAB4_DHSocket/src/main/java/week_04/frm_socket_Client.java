package week_04;

public class frm_socket_Client extends javax.swing.JFrame {

    private LabUi ui;
    private SocketProtocol.Channel channel;
    private boolean closed;

    private record Connected(SocketProtocol.Channel channel, String fingerprint) {}

    private void updateControls() {
        boolean connected = channel != null;
        btn_connect.setEnabled(!connected);
        btn_disconnect.setEnabled(connected);
        btn_send.setEnabled(connected);
        txt_host.setEditable(!connected);
        txt_port.setEditable(!connected);
    }

    private void closeChannel() {
        SocketProtocol.Channel active = channel;
        channel = null;
        updateControls();
        if (active != null) {
            try {
                active.close();
            } catch (java.io.IOException ex) {
                LabUi.append(txt_log, LabUi.error(ex));
            }
        }
    }

    public frm_socket_Client() {
        initComponents();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        ui = new LabUi(this, lbl_status);
        updateControls();
        LabUi.onClose(this, () -> {
            closed = true;
            closeChannel();
        });
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("TCP Socket Client");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));

        lbl_host = new javax.swing.JLabel();
        lbl_host.setText("Máy chủ");

        txt_host = new javax.swing.JTextField();
        txt_host.setText("127.0.0.1");

        lbl_port = new javax.swing.JLabel();
        lbl_port.setText("Cổng");

        txt_port = new javax.swing.JTextField();
        txt_port.setText("12345");

        btn_connect = new javax.swing.JButton();
        btn_connect.setText("Connect");
        btn_connect.addActionListener(this::btn_connectActionPerformed);

        btn_disconnect = new javax.swing.JButton();
        btn_disconnect.setText("Disconnect");
        btn_disconnect.addActionListener(this::btn_disconnectActionPerformed);

        lbl_message = new javax.swing.JLabel();
        lbl_message.setText("Thông điệp (UTF-8)");

        txt_message = new javax.swing.JTextArea();
        txt_message.setLineWrap(true);
        txt_message_scroll = new javax.swing.JScrollPane(txt_message);

        btn_send = new javax.swing.JButton();
        btn_send.setText("Send to Server");
        btn_send.addActionListener(this::btn_sendActionPerformed);

        lbl_log = new javax.swing.JLabel();
        lbl_log.setText("Nhật ký gửi thông điệp");

        txt_log = new javax.swing.JTextArea();
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        txt_log_scroll = new javax.swing.JScrollPane(txt_log);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Chưa kết nối.");

        setTitle("TCP Socket Client | DH và AES-GCM");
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
                    .addComponent(lbl_host, 65, 65, 65)
                    .addGap(10)
                    .addComponent(txt_host, 150, 150, 150)
                    .addGap(10)
                    .addComponent(lbl_port, 40, 40, 40)
                    .addGap(10)
                    .addComponent(txt_port, 80, 80, 80)
                    .addGap(10)
                    .addComponent(btn_connect, 125, 125, 125)
                    .addGap(10)
                    .addComponent(btn_disconnect, 140, 140, 140)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lbl_message, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(txt_message_scroll, 420, 650, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(btn_send, 150, 150, 150)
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
                    .addComponent(lbl_host, 24, 24, 24)
                    .addComponent(txt_host, 30, 30, 30)
                    .addComponent(lbl_port, 24, 24, 24)
                    .addComponent(txt_port, 30, 30, 30)
                    .addComponent(btn_connect, 34, 34, 34)
                    .addComponent(btn_disconnect, 34, 34, 34))
                .addGap(8)
                .addComponent(lbl_message, 24, 24, 24)
                .addGap(8)
                .addComponent(txt_message_scroll, 70, 70, Short.MAX_VALUE)
                .addGap(8)
                .addComponent(btn_send, 34, 34, 34)
                .addGap(8)
                .addComponent(lbl_log, 24, 24, 24)
                .addGap(8)
                .addComponent(txt_log_scroll, 75, 160, Short.MAX_VALUE)
                .addGap(8)
                .addComponent(lbl_status, 24, 24, 24)
                .addGap(18)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_connectActionPerformed(java.awt.event.ActionEvent event) {
        String host = txt_host.getText().strip();
        String port = txt_port.getText();
        ui.recorded("Client", "CONNECT", "Đang bắt tay Diffie–Hellman...", () -> {
            SocketProtocol.Channel session = SocketProtocol.connect(host, SocketProtocol.parsePort(port));
            try {
                return new Connected(session, session.fingerprint());
            } catch (Exception ex) {
                session.close();
                throw ex;
            }
        }, session -> {
            channel = session.channel();
            if (closed) {
                closeChannel();
            } else {
                updateControls();
                LabUi.append(txt_log, "Đã kết nối " + host + ":" + port + " | Vân tay AES " + session.fingerprint());
            }
        }, "Đã thiết lập khóa AES-GCM.", error -> ui.message(LabUi.error(error), false));
    }

    private void btn_sendActionPerformed(java.awt.event.ActionEvent event) {
        SocketProtocol.Channel active = channel;
        String plain = txt_message.getText();
        ui.recorded("Client", "SEND", "Đang gửi...", () -> active.send(plain),
                text -> LabUi.append(txt_log, "Ciphertext  " + text), "Đã gửi thông điệp.", error -> {
                    if (error instanceof java.io.IOException) {
                        closeChannel();
                    }
                    ui.message(LabUi.error(error), false);
                });
    }

    private void btn_disconnectActionPerformed(java.awt.event.ActionEvent event) {
        closeChannel();
        LabUi.append(txt_log, "Đã ngắt kết nối.");
        ui.recorded("Client", "DISCONNECT", "Đang ghi lịch sử...", () -> null,
                unused -> updateControls(), "Đã ngắt kết nối.", error -> ui.message(LabUi.error(error), false));
    }

    public static void main(String[] args) {
        LabUi.show(frm_socket_Client::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_host;
    private javax.swing.JTextField txt_host;
    private javax.swing.JLabel lbl_port;
    private javax.swing.JTextField txt_port;
    private javax.swing.JButton btn_connect;
    private javax.swing.JButton btn_disconnect;
    private javax.swing.JLabel lbl_message;
    private javax.swing.JTextArea txt_message;
    private javax.swing.JScrollPane txt_message_scroll;
    private javax.swing.JButton btn_send;
    private javax.swing.JLabel lbl_log;
    private javax.swing.JTextArea txt_log;
    private javax.swing.JScrollPane txt_log_scroll;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
