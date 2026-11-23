package week_03;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.Signature;
import java.security.SignatureException;

public final class ECCSignature {
    public static String sign(KeyPair keys, String message) throws GeneralSecurityException {
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(keys.getPrivate());
        signature.update(CryptoSupport.utf8(message));
        return CryptoSupport.b64(signature.sign());
    }

    public static boolean verify(KeyPair keys, String message, String encodedSignature)
            throws GeneralSecurityException {
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initVerify(keys.getPublic());
        signature.update(CryptoSupport.utf8(message));
        try {
            return signature.verify(CryptoSupport.unb64(encodedSignature));
        } catch (SignatureException | IllegalArgumentException ex) {
            return false;
        }
    }
}
