package week_04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

final class FileTextIO {
    private FileTextIO() {}

    static Path choose(JFrame owner, boolean save) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Tệp văn bản (*.txt)", "txt"));
        if (save) {
            chooser.setSelectedFile(new java.io.File("descs_ciphertext.txt"));
        }
        int result = save ? chooser.showSaveDialog(owner) : chooser.showOpenDialog(owner);
        if (result != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        Path path = chooser.getSelectedFile().toPath();
        if (save && Files.exists(path) && JOptionPane.showConfirmDialog(owner,
                "Ghi đè tệp đã chọn?", "Lưu bản mã", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return null;
        }
        return path;
    }

    static String read(Path file) throws IOException {
        return Files.readString(file);
    }

    static Path write(Path file, String text) throws IOException {
        return Files.writeString(file, text);
    }
}
