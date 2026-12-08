package week_05;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.mindrot.jbcrypt.BCrypt;

public final class BCryptUtil {
    public static final int COST = 12;
    private static final Pattern LAB_HASH = Pattern.compile("\\$2a\\$12\\$[./A-Za-z0-9]{53}");

    private BCryptUtil() {
    }

    public static String hash(String password) {
        if (password.codePointCount(0, password.length()) < 8) {
            throw new IllegalArgumentException("Mật khẩu phải có ít nhất 8 ký tự.");
        }
        validateLength(password);
        return BCrypt.hashpw(password, BCrypt.gensalt(COST));
    }

    public static boolean verify(String password, String hash) {
        if (hash == null || !LAB_HASH.matcher(hash).matches()) {
            throw new IllegalArgumentException("Hãy nhập chuỗi BCrypt $2a$12$ hợp lệ dài 60 ký tự.");
        }
        validateLength(password);
        return BCrypt.checkpw(password, hash);
    }

    static void validateLength(String password) {
        byte[] bytes = password.getBytes(StandardCharsets.UTF_8);
        try {
            if (bytes.length > 72) {
                throw new IllegalArgumentException("Mật khẩu BCrypt có thể dài tối đa 72 byte UTF-8.");
            }
        } finally {
            Arrays.fill(bytes, (byte) 0);
        }
    }
}
