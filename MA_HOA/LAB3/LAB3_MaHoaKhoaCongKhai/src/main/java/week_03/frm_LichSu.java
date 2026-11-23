package week_03;

public class frm_LichSu extends javax.swing.JFrame {
    private final LabUi ui;
    private final javax.swing.table.DefaultTableModel rows = new javax.swing.table.DefaultTableModel(
            new Object[]{"ID", "Thuật toán", "Thao tác", "Đầu vào (byte)", "Thành công", "Thời gian"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public frm_LichSu() {
        initComponents();
        ui = new LabUi(this, lbl_status);
        tbl_history.setModel(rows);
        tbl_history.setRowHeight(27);
        tbl_history.setFillsViewportHeight(true);
        tbl_history.getTableHeader().setReorderingAllowed(false);
        tbl_history.getColumnModel().getColumn(0).setPreferredWidth(48);
        tbl_history.getColumnModel().getColumn(5).setPreferredWidth(180);
        refresh();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_title.setText("Lịch sử thao tác");
        lbl_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));

        lbl_subtitle = new javax.swing.JLabel();
        lbl_subtitle.setText("100 bản ghi mới nhất trong dbo.History");

        scroll_history = new javax.swing.JScrollPane();

        tbl_history = new javax.swing.JTable();

        btn_refresh = new javax.swing.JButton();
        btn_refresh.setText("Tải lại");
        btn_refresh.addActionListener(this::btn_refreshActionPerformed);

        lbl_status = new javax.swing.JLabel();
        lbl_status.setText("Đang tải dữ liệu...");

        scroll_history.setViewportView(tbl_history);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lịch sử thao tác");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_title, 450, 838, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(lbl_subtitle, 450, 838, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(scroll_history, 450, 838, Short.MAX_VALUE)
                        .addGap(22))
                .addGroup(layout.createSequentialGroup()
                        .addGap(22)
                        .addComponent(btn_refresh, 112, 112, 112)
                        .addGap(12)
                        .addComponent(lbl_status, 714, 714, 714)
                        .addGap(22))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(20)
                .addComponent(lbl_title, 39, 39, 39)
                .addGap(1)
                .addComponent(lbl_subtitle, 21, 21, 21)
                .addGap(3)
                .addComponent(scroll_history, 365, 365, 365)
                .addGap(9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(btn_refresh, 34, 34, 34)
                            .addComponent(lbl_status, 29, 29, 29))
                .addGap(20)
        );
        pack();
    }//GEN-END:initComponents
    // </editor-fold>

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent event) {
        refresh();
    }

    private void refresh() {
        rows.setRowCount(0);
        ui.run("Đang tải dữ liệu...", HistoryDao::latest, entries -> {
            java.time.format.DateTimeFormatter dateTime = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            for (HistoryDao.Entry entry : entries) {
                rows.addRow(new Object[]{entry.id(), entry.algorithm(), entry.operation(), entry.inputLength(),
                    entry.success() ? "Có" : "Không", dateTime.format(entry.createdAt())});
            }
            ui.message("Đã tải " + entries.size() + " bản ghi.", true);
        }, ex -> ui.message("Không tải được lịch sử. " + LabUi.error(ex), false));
    }

    public static void main(String[] args) {
        LabUi.show(frm_LichSu::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_subtitle;
    private javax.swing.JScrollPane scroll_history;
    private javax.swing.JTable tbl_history;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
