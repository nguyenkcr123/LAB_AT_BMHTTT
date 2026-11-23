package week_03;

import java.nio.file.Path;
import java.security.KeyPair;
import java.util.Arrays;
import java.util.function.Consumer;
import javax.crypto.AEADBadTagException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.filechooser.FileNameExtensionFilter;

final class KeyDialogs {
    private final JFrame owner;
    private final LabUi ui;
    private final KeyFiles.Purpose purpose;

    KeyDialogs(JFrame owner, LabUi ui, KeyFiles.Purpose purpose) {
        this.owner = owner;
        this.ui = ui;
        this.purpose = purpose;
    }

    void save(KeyPair keys) {
        if (keys == null) {
            ui.message("Chưa có khóa để lưu.", false);
            return;
        }
        boolean includePrivate = false;
        if (keys.getPrivate() != null) {
            Object[] options = {"Lưu cặp khóa", "Chỉ lưu khóa công khai", "Hủy"};
            int option = JOptionPane.showOptionDialog(owner, "Chọn phần khóa cần lưu.",
                    "Save Keys", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            if (option < 0 || option == 2) {
                return;
            }
            includePrivate = option == 0;
        }
        JFileChooser chooser = chooser();
        chooser.setSelectedFile(new java.io.File(purpose.name().toLowerCase(java.util.Locale.ROOT) + ".lab3key"));
        if (chooser.showSaveDialog(owner) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path path = chooser.getSelectedFile().toPath();
        if (!path.getFileName().toString().toLowerCase(java.util.Locale.ROOT).endsWith(".lab3key")) {
            path = path.resolveSibling(path.getFileName() + ".lab3key");
        }
        if (java.nio.file.Files.exists(path)) {
            ui.message("Tệp đã tồn tại. Chọn tên tệp mới để lưu khóa.", false);
            return;
        }

        char[] password = includePrivate ? password("Đặt mật khẩu cho tệp khóa (ít nhất 12 ký tự).") : new char[0];
        if (password == null) {
            return;
        }
        if (includePrivate && !confirm(password)) {
            Arrays.fill(password, '\0');
            return;
        }

        Path destination = path;
        boolean savePrivate = includePrivate;
        ui.run("Đang lưu khóa...", () -> {
            try {
                KeyFiles.save(destination, purpose, keys, savePrivate, password);
                return destination.getFileName();
            } finally {
                Arrays.fill(password, '\0');
            }
        }, name -> ui.message("Đã lưu tệp " + name + ".", true),
                ex -> ui.message("Lưu khóa thất bại. " + LabUi.error(ex), false));
    }

    void load(Consumer<KeyPair> onKeys) {
        JFileChooser chooser = chooser();
        if (chooser.showOpenDialog(owner) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        String[] lines;
        try {
            lines = KeyFiles.inspect(chooser.getSelectedFile().toPath(), purpose);
        } catch (Exception ex) {
            ui.message("Nạp khóa thất bại. " + LabUi.error(ex), false);
            return;
        }
        char[] password = lines.length == 5 ? password("Nhập mật khẩu của tệp khóa.") : new char[0];
        if (password == null) {
            return;
        }
        ui.run("Đang nạp khóa...", () -> {
            try {
                return KeyFiles.load(lines, purpose, password);
            } finally {
                Arrays.fill(password, '\0');
            }
        }, keys -> {
            onKeys.accept(keys);
            ui.message("Đã nạp " + (keys.getPrivate() == null ? "khóa công khai." : "cặp khóa."), true);
        }, ex -> ui.message(ex instanceof AEADBadTagException
                ? "Nạp khóa thất bại. Mật khẩu sai hoặc tệp đã bị sửa."
                : "Nạp khóa thất bại. " + LabUi.error(ex), false));
    }

    private boolean confirm(char[] original) {
        if (original.length < 12) {
            ui.message("Mật khẩu tệp khóa phải có ít nhất 12 ký tự.", false);
            return false;
        }
        char[] confirmation = password("Nhập lại mật khẩu.");
        if (confirmation == null) {
            return false;
        }
        try {
            if (Arrays.equals(original, confirmation)) {
                return true;
            }
            ui.message("Hai lần nhập mật khẩu chưa khớp.", false);
            return false;
        } finally {
            Arrays.fill(confirmation, '\0');
        }
    }

    private JFileChooser chooser() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Tệp khóa LAB3 (*.lab3key)", "lab3key"));
        return chooser;
    }

    private char[] password(String prompt) {
        JPasswordField input = new JPasswordField(24);
        int choice = JOptionPane.showConfirmDialog(owner, new Object[]{prompt, input},
                "Mật khẩu tệp khóa", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        char[] value = choice == JOptionPane.OK_OPTION ? input.getPassword() : null;
        input.setText("");
        return value;
    }
}
