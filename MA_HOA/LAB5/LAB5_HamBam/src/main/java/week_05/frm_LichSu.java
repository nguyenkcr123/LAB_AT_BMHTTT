package week_05;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class frm_LichSu extends javax.swing.JFrame {
    public frm_LichSu() {
        initComponents();
        cbo_category.setModel(new javax.swing.DefaultComboBoxModel<>(HistoryDao.Category.values()));
        cbo_category.addActionListener(event -> refresh());
        tbl_history.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        setLocationRelativeTo(null);
        refresh();
    }

    private void refresh() {
        HistoryDao.Category category = (HistoryDao.Category) cbo_category.getSelectedItem();
        DbConfig config = DbConfig.active();
        showRows(category, List.of());
        if (config == null) {
            LabUi.status(lbl_status, "Chưa kết nối SQL Server. Hãy kiểm tra kết nối rồi tải lại.");
            return;
        }
        LabUi.run(this, lbl_status, () -> HistoryDao.load(config, category), rows -> {
            showRows(category, rows);
            LabUi.status(lbl_status, rows.isEmpty() ? "Chưa có thao tác trong mục này."
                    : "Đã tải " + rows.size() + " bản ghi mới nhất.");
        }, btn_refresh, cbo_category);
    }

    private void showRows(HistoryDao.Category category, List<Object[]> rows) {
        tbl_history.setModel(new DefaultTableModel(rows.toArray(Object[][]::new), category.columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        int[] widths = switch (category) {
            case DIGESTS -> new int[]{48, 98, 65, 160, 880, 160};
            case CERTIFICATES -> new int[]{48, 305, 250, 485, 160};
            case AUTH -> new int[]{60, 237, 150, 140, 180};
        };
        for (int column = 0; column < widths.length; column++) {
            tbl_history.getColumnModel().getColumn(column).setPreferredWidth(widths[column]);
        }
    }

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
        refresh();
    }//GEN-LAST:event_btn_refreshActionPerformed

    public static void main(String[] args) {
        LabUi.launch(frm_LichSu::new);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_title = new javax.swing.JLabel();
        lbl_category = new javax.swing.JLabel();
        cbo_category = new javax.swing.JComboBox<>();
        btn_refresh = new javax.swing.JButton();
        tbl_history = new javax.swing.JTable();
        scroll_tbl_history = new javax.swing.JScrollPane();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("LAB 5 | Lịch sử SQL Server");

        lbl_title.setText("Lịch sử thao tác");
        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 25));
        lbl_title.setForeground(new java.awt.Color(0x17345a));
        lbl_category.setText("Loại thao tác");
        btn_refresh.setText("Tải lại");
        btn_refresh.addActionListener(this::btn_refreshActionPerformed);
        scroll_tbl_history.setViewportView(tbl_history);
        lbl_status.setText("Kết nối SQL Server để đọc 100 bản ghi gần nhất.");
        lbl_status.setForeground(new java.awt.Color(0x4c6078));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_title, 72, 1020, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_category, 110, 110, 110)
                        .addGap(10)
                        .addComponent(cbo_category, 240, 240, 240)
                        .addGap(10)
                        .addComponent(btn_refresh, 115, 115, 115)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(scroll_tbl_history, 72, 1020, 32767)
                        .addGap(24))
                .addGroup(layout.createSequentialGroup().addGap(24)
                        .addComponent(lbl_status, 72, 1020, 32767)
                        .addGap(24)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(15)
                        .addComponent(lbl_title, 39, 39, 39)
                        .addGap(6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                .addComponent(lbl_category, 26, 26, 26)
                                .addComponent(cbo_category, 33, 33, 33)
                                .addComponent(btn_refresh, 33, 33, 33))
                        .addGap(6)
                        .addComponent(scroll_tbl_history, 145, 320, 32767)
                        .addGap(6)
                        .addComponent(lbl_status, 25, 25, 25)
                        .addGap(17)));
        pack();
    }//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_category;
    private javax.swing.JComboBox<HistoryDao.Category> cbo_category;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JTable tbl_history;
    private javax.swing.JScrollPane scroll_tbl_history;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
