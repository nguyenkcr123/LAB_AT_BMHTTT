package week_05;

import java.awt.Color;
import java.awt.Component;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;

final class LabUi {
    private LabUi() {
    }

    static void launch(Supplier<JFrame> form) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ignored) {
                // Giữ giao diện Swing mặc định nếu hệ điều hành không cung cấp giao diện riêng.
            }
            form.get().setVisible(true);
        });
    }

    static <T> void run(JFrame owner, JLabel status, Callable<T> work, Consumer<T> complete,
                        Component... controls) {
        status.setText("Đang xử lý…");
        for (Component control : controls) {
            control.setEnabled(false);
        }
        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws Exception {
                return work.call();
            }

            @Override
            protected void done() {
                try {
                    T value = get();
                    if (owner.isDisplayable()) {
                        complete.accept(value);
                    }
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    status.setText("Thao tác bị gián đoạn.");
                } catch (ExecutionException ex) {
                    if (owner.isDisplayable()) {
                        Throwable cause = ex.getCause();
                        status.setText("Thao tác thất bại.");
                        JOptionPane.showMessageDialog(owner, cause.getMessage(), "Lab 5", JOptionPane.ERROR_MESSAGE);
                    }
                } finally {
                    for (Component control : controls) {
                        control.setEnabled(true);
                    }
                }
            }
        }.execute();
    }

    static void status(JLabel label, String text) {
        label.setText(text);
        label.setToolTipText(text);
    }

    static void verdict(JLabel label, boolean matches, String positive, String negative) {
        label.setText(matches ? positive : negative);
        label.setForeground(matches ? new Color(0x167043) : new Color(0xA4262C));
    }
}
