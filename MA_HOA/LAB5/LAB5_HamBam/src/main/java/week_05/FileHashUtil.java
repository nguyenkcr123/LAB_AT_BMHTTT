package week_05;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class FileHashUtil {
    private static final Pattern SIDECAR = Pattern.compile("([0-9a-fA-F]{64})(?:[ \\t]+[^\\r\\n]*)?");

    private FileHashUtil() {
    }

    public static String sha256(Path file) throws IOException, NoSuchAlgorithmException {
        return HashUtil.hashFile(file, "SHA-256");
    }

    public static Path sidecar(Path file) {
        return file.resolveSibling(file.getFileName() + ".sha256");
    }

    public static Path saveHash(Path file, boolean overwrite) throws IOException, NoSuchAlgorithmException {
        Path destination = sidecar(file);
        String contents = sha256(file) + "  " + file.getFileName() + "\n";
        if (overwrite) {
            Files.writeString(destination, contents);
        } else {
            Files.writeString(destination, contents, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
        }
        return destination;
    }

    public static Verification verify(Path file) throws IOException, NoSuchAlgorithmException {
        Path saved = sidecar(file);
        String text;
        try {
            text = Files.readString(saved).strip();
        } catch (NoSuchFileException ex) {
            throw new IOException("Chưa có " + saved.getFileName() + ". Hãy bấm Lưu .sha256 trước.", ex);
        }
        Matcher matcher = SIDECAR.matcher(text);
        if (!matcher.matches()) {
            throw new IOException("Tệp .sha256 phải chứa 64 ký tự HEX và có thể kèm tên tệp.");
        }
        return new Verification(matcher.group(1).toLowerCase(Locale.ROOT), sha256(file));
    }

    public record Verification(String expected, String actual) {
        public boolean matches() {
            return expected.equals(actual);
        }
    }
}
