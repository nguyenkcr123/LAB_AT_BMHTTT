package week_04;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.swing.AbstractButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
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

    static void show(Supplier<JFrame> create) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
                // Keep the Swing default.
            }
            create.get().setVisible(true);
        });
    }

    static void onClose(JFrame frame, Runnable action) {
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent event) {
                action.run();
            }
        });
    }

    static void append(JTextArea area, String line) {
        area.append(line + "\n");
        area.setCaretPosition(area.getDocument().getLength());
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

    <T> void recorded(String actor, String action, String working, Callable<T> work, Consumer<T> done,
            String completed, Consumer<Throwable> failed) {
        run(working, () -> {
            T result;
            try {
                result = work.call();
            } catch (Exception ex) {
                HistoryDao.record(actor, action, false);
                throw ex;
            }
            return new RecordedResult<>(result, HistoryDao.record(actor, action, true));
        }, record -> {
            done.accept(record.value());
            message(completed + record.warning(), true);
        }, failed);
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
            return "AES-GCM từ chối bản mã vì xác thực thất bại.";
        }
        if (error instanceof javax.crypto.BadPaddingException) {
            return "Giải mã DES thất bại. Kiểm tra khóa và bản mã.";
        }
        String message = error.getMessage();
        return message == null || message.isBlank() ? error.getClass().getSimpleName() : message;
    }

    private record RecordedResult<T>(T value, String warning) {}
}
