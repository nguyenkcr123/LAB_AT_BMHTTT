package week_03;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import javax.swing.AbstractButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;

final class LabUi {
    private static final Color SUCCESS = new Color(20, 102, 62);
    private static final Color ERROR = new Color(156, 36, 49);
    private static final Color NEUTRAL = new Color(49, 65, 85);

    private final JFrame frame;
    private final JLabel status;

    LabUi(JFrame frame, JLabel status) {
        this.frame = frame;
        this.status = status;
    }

    static void show(java.util.function.Supplier<JFrame> create) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
                // Retain Swing's default look and feel.
            }
            create.get().setVisible(true);
        });
    }

    void message(String text, boolean success) {
        status.setText(text);
        status.setToolTipText(text);
        status.setForeground(success ? SUCCESS : ERROR);
    }

    <T> void run(String working, Callable<T> work, Consumer<T> done, Consumer<Throwable> failed) {
        status.setText(working);
        status.setToolTipText(working);
        status.setForeground(NEUTRAL);
        List<AbstractButton> disabled = new ArrayList<>();
        disableButtons(frame.getContentPane(), disabled);
        frame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws Exception {
                return work.call();
            }

            @Override
            protected void done() {
                disabled.forEach(button -> button.setEnabled(true));
                frame.setCursor(Cursor.getDefaultCursor());
                try {
                    done.accept(get());
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    failed.accept(ex);
                } catch (ExecutionException ex) {
                    failed.accept(ex.getCause());
                }
            }
        }.execute();
    }

    private static void disableButtons(Container parent, List<AbstractButton> disabled) {
        for (Component component : parent.getComponents()) {
            if (component instanceof AbstractButton button && button.isEnabled()) {
                button.setEnabled(false);
                disabled.add(button);
            } else if (component instanceof Container child) {
                disableButtons(child, disabled);
            }
        }
    }

    static String error(Throwable error) {
        if (error instanceof javax.crypto.AEADBadTagException) {
            return "Xác thực GCM thất bại do khóa sai hoặc dữ liệu đã bị sửa.";
        }
        if (error instanceof javax.crypto.BadPaddingException) {
            return "Giải mã OAEP thất bại do khóa sai hoặc bản mã đã bị sửa.";
        }
        String message = error.getMessage();
        return message == null || message.isBlank() ? error.getClass().getSimpleName() : message;
    }

    static Color resultColor(boolean valid) {
        return valid ? SUCCESS : ERROR;
    }
}
