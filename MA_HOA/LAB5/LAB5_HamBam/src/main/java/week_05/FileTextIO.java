package week_05;

import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

final class FileTextIO {
    private FileTextIO() {
    }

    static Path chooseFile(JFrame owner, FileNameExtensionFilter filter) {
        JFileChooser chooser = new JFileChooser();
        if (filter != null) {
            chooser.setFileFilter(filter);
        }
        return chooser.showOpenDialog(owner) == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile().toPath() : null;
    }

    static Path chooseDestination(JFrame owner, String name, FileNameExtensionFilter filter) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(filter);
        chooser.setSelectedFile(new java.io.File(name));
        if (chooser.showSaveDialog(owner) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        Path file = chooser.getSelectedFile().toPath();
        return !java.nio.file.Files.exists(file) || confirmOverwrite(owner, file) ? file : null;
    }

    static boolean confirmOverwrite(JFrame owner, Path file) {
        return JOptionPane.showConfirmDialog(owner, "Ghi đè tệp " + file.getFileName() + "?",
                "Xác nhận ghi đè", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
