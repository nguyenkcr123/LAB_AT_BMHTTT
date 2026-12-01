package week_04;

public class frm_LichSu extends javax.swing.JFrame {

    private LabUi ui;
    private javax.swing.table.DefaultTableModel model;

    private void refresh() {
        ui.run("Đang đọc SQL Server...", () -> HistoryDao.recent(DbConfig.active()), events -> {
            model.setRowCount(0);
            for (HistoryDao.Event event : events) {
                model.addRow(new Object[]{event.id(), event.time().toString().replace('T', ' '),
                    event.actor(), event.action(), event.result()});
            }
            ui.message("Đã tải " + events.size() + " sự kiện.", true);
        }, error -> ui.message(LabUi.error(error), false));
    }

    public frm_LichSu() {
        initComponents();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        ui = new LabUi(this, lbl_status);
        model = new javax.swing.table.DefaultTableModel(
                new String[]{"ID", "Thời gian", "Vai trò", "Thao tác", "Kết quả"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbl_history.setModel(model);
        tbl_history.setRowHeight(24);
        tbl_history.getTableHeader().setReorderingAllowed(false);
        int[] widths = {50, 185, 95, 200, 100};
        for (int i = 0; i < widths.length; i++) {
            tbl_history.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        if (DbConfig.active() != null) {
            refresh();
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Lịch sử thao tác");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));

        btn_refresh = new javax.swing.JButton();
        btn_refresh.setText("Tải lại");
        btn_refresh.addActionListener(this::btn_refreshActionPerformed);

        lbl_limit = new javax.swing.JLabel();
        lbl_limit.setText("200 sự kiện gần nhất");

        tbl_history = new javax.swing.JTable();
        tbl_history_scroll = new javax.swing.JScrollPane(tbl_history);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Kết nối SQL Server để xem lịch sử.");

        setTitle("Lịch sử thao tác | LAB 4");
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
                    .addComponent(btn_refresh, 115, 115, 115)
                    .addGap(10)
                    .addComponent(lbl_limit, 250, 525, Short.MAX_VALUE)
                    .addGap(22))
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(tbl_history_scroll, 420, 650, Short.MAX_VALUE)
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
                    .addComponent(btn_refresh, 34, 34, 34)
                    .addComponent(lbl_limit, 24, 24, 24))
                .addGap(8)
                .addComponent(tbl_history_scroll, 170, 330, Short.MAX_VALUE)
                .addGap(8)
                .addComponent(lbl_status, 24, 24, 24)
                .addGap(18)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent event) {
        refresh();
    }

    public static void main(String[] args) {
        LabUi.show(frm_LichSu::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JLabel lbl_limit;
    private javax.swing.JTable tbl_history;
    private javax.swing.JScrollPane tbl_history_scroll;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
