package week_05;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.X500NameBuilder;
import org.bouncycastle.asn1.x500.style.BCStyle;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;

public final class SSLUtil {
    private SSLUtil() {
    }

    public static X509Certificate generate(String cn, String o, String ou, String l, String st, String c)
            throws Exception {
        if (cn.isBlank()) {
            throw new IllegalArgumentException("CN (Common Name) không được để trống.");
        }
        String country = c.strip().toUpperCase(Locale.ROOT);
        if (!country.isEmpty() && !country.matches("[A-Z]{2}")) {
            throw new IllegalArgumentException("C (Country) phải gồm hai chữ cái, ví dụ VN.");
        }

        X500NameBuilder dn = new X500NameBuilder(BCStyle.INSTANCE);
        add(dn, BCStyle.CN, cn);
        add(dn, BCStyle.O, o);
        add(dn, BCStyle.OU, ou);
        add(dn, BCStyle.L, l);
        add(dn, BCStyle.ST, st);
        if (!country.isEmpty()) {
            dn.addRDN(BCStyle.C, country);
        }
        X500Name name = dn.build();

        SecureRandom random = new SecureRandom();
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048, random);
        KeyPair pair = generator.generateKeyPair();
        BigInteger serial = new BigInteger(128, random).setBit(127);
        Instant now = Instant.now();
        var builder = new JcaX509v3CertificateBuilder(name, serial, Date.from(now.minusSeconds(60)),
                Date.from(now.plus(365, ChronoUnit.DAYS)), name, pair.getPublic());
        var signer = new JcaContentSignerBuilder("SHA256withRSA").build(pair.getPrivate());
        X509Certificate certificate = new JcaX509CertificateConverter().getCertificate(builder.build(signer));
        verify(certificate);
        return certificate;
    }

    private static void add(X500NameBuilder dn, ASN1ObjectIdentifier field, String value) {
        if (!value.isBlank()) {
            dn.addRDN(field, new DERUTF8String(value.strip()));
        }
    }

    public static X509Certificate load(Path file) throws IOException, CertificateException {
        try (InputStream input = Files.newInputStream(file)) {
            return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(input);
        }
    }

    public static void verify(X509Certificate certificate) throws Exception {
        if (!certificate.getSubjectX500Principal().equals(certificate.getIssuerX500Principal())) {
            throw new CertificateException("Subject và Issuer phải trùng nhau đối với chứng chỉ tự ký.");
        }
        if (!"1.2.840.113549.1.1.11".equals(certificate.getSigAlgOID())
                || !(certificate.getPublicKey() instanceof RSAPublicKey rsa)
                || rsa.getModulus().bitLength() < 2048) {
            throw new CertificateException("Cần chữ ký SHA256withRSA và khóa RSA từ 2048 bit.");
        }
        certificate.checkValidity();
        certificate.verify(certificate.getPublicKey());
    }

    public static String toPem(X509Certificate certificate) throws CertificateException {
        String base64 = Base64.getMimeEncoder(64, new byte[]{'\n'}).encodeToString(certificate.getEncoded());
        return "-----BEGIN CERTIFICATE-----\n" + base64 + "\n-----END CERTIFICATE-----\n";
    }

    public static String fingerprint(X509Certificate certificate) throws Exception {
        return HashUtil.toHex(MessageDigest.getInstance("SHA-256").digest(certificate.getEncoded()));
    }

    public static String serialHex(X509Certificate certificate) {
        return certificate.getSerialNumber().toString(16).toUpperCase(Locale.ROOT);
    }

    public static String describe(X509Certificate certificate) throws Exception {
        RSAPublicKey rsa = (RSAPublicKey) certificate.getPublicKey();
        return """
                Subject       %s
                Issuer        %s
                Serial        %s
                Hiệu lực từ   %s
                Hiệu lực đến  %s
                Thuật toán    %s, RSA %d bit
                SHA-256       %s
                """.formatted(certificate.getSubjectX500Principal(), certificate.getIssuerX500Principal(),
                serialHex(certificate), certificate.getNotBefore(), certificate.getNotAfter(),
                certificate.getSigAlgName(), rsa.getModulus().bitLength(), fingerprint(certificate));
    }
}
