package week_05;

import java.security.NoSuchAlgorithmException;

public final class MD5Util {
    private MD5Util() {
    }

    public static String md5(String text) throws NoSuchAlgorithmException {
        return HashUtil.hashText(text, "MD5");
    }
}
