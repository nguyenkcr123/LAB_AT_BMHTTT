package week_03;

import java.security.KeyPair;
import java.util.function.Consumer;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import week_03.HistoryDao.Operation;

final class CryptoActions {
    enum Mode {
        RSA("RSA"), ECC("ECC"), HYBRID("RSA-AES"), ECDSA("ECDSA");

        final String algorithm;

        Mode(String algorithm) {
            this.algorithm = algorithm;
        }
    }

    record Result(String value, boolean success, String message) {
    }

    private final Mode mode;
    private final LabUi ui;
    private KeyPair keys;

    CryptoActions(Mode mode, LabUi ui) {
        this.mode = mode;
        this.ui = ui;
    }

    void generate(int bits, Consumer<KeyPair> onKeys) {
        ui.run("Đang tạo cặp khóa...", () -> switch (mode) {
            case RSA, HYBRID -> RSACipher.generateKeys(bits);
            case ECC, ECDSA -> ECCCipher.generateKeys();
        }, generated -> {
            replaceKeys(generated, onKeys);
            ui.message("Đã tạo cặp khóa mới.", true);
        }, ex -> ui.message("Tạo khóa thất bại. " + LabUi.error(ex), false));
    }

    void replaceKeys(KeyPair updated, Consumer<KeyPair> onKeys) {
        keys = updated;
        onKeys.accept(updated);
    }

    KeyPair keys() {
        return keys;
    }

    void perform(Operation operation, String input, String signature, Consumer<Result> onResult) {
        KeyPair current = keys;
        ui.run("Đang xử lý " + operation + "...", () -> {
            int length = inputLength(operation, input);
            Result result;
            try {
                requireKey(current, operation);
                result = switch (operation) {
                    case ENCRYPT -> new Result(encrypt(current, input), true, "Mã hóa thành công (" + length + " byte).");
                    case DECRYPT -> new Result(decrypt(current, input), true, "Giải mã thành công.");
                    case SIGN -> new Result(ECCSignature.sign(current, input), true, "Đã ký bằng khóa riêng.");
                    case VERIFY -> {
                        boolean valid = ECCSignature.verify(current, input, signature);
                        yield new Result("", valid, valid ? "Chữ ký hợp lệ." : "Chữ ký không hợp lệ.");
                    }
                };
            } catch (Exception ex) {
                result = new Result("", false, LabUi.error(ex));
            }
            String log = HistoryDao.log(mode.algorithm, operation, length, result.success());
            return new Result(result.value(), result.success(), result.message() + "  " + log);
        }, onResult, ex -> ui.message(LabUi.error(ex), false));
    }

    void encrypt(JTextArea plain, JTextArea cipher) {
        perform(Operation.ENCRYPT, plain.getText(), "", result -> {
            cipher.setText(result.value());
            cipher.setCaretPosition(0);
            ui.message(result.message(), result.success());
        });
    }

    void decrypt(JTextArea cipher, JTextArea plain) {
        String input = cipher.getText();
        plain.setText("");
        perform(Operation.DECRYPT, input, "", result -> {
            plain.setText(result.value());
            plain.setCaretPosition(0);
            ui.message(result.message(), result.success());
        });
    }

    static void showKeys(KeyPair keys, JTextArea publicArea, JLabel privateLabel) {
        publicArea.setText(CryptoSupport.b64(keys.getPublic().getEncoded()));
        publicArea.setCaretPosition(0);
        privateLabel.setText(keys.getPrivate() == null ? "Khóa riêng chưa được nạp" : "Khóa riêng đã sẵn sàng và được ẩn");
    }

    private String encrypt(KeyPair keys, String input) throws Exception {
        return switch (mode) {
            case RSA -> RSACipher.encrypt(keys, input);
            case ECC -> ECCCipher.encrypt(keys, input);
            case HYBRID -> RSA_AES_Cipher.encrypt(keys, input);
            case ECDSA -> throw new IllegalStateException("Chọn chức năng Sign hoặc Verify.");
        };
    }

    private String decrypt(KeyPair keys, String input) throws Exception {
        return switch (mode) {
            case RSA -> RSACipher.decrypt(keys, input);
            case ECC -> ECCCipher.decrypt(keys, input);
            case HYBRID -> RSA_AES_Cipher.decrypt(keys, input);
            case ECDSA -> throw new IllegalStateException("Chọn chức năng Sign hoặc Verify.");
        };
    }

    private static void requireKey(KeyPair keys, Operation operation) {
        if (keys == null) {
            throw new IllegalStateException("Hãy tạo hoặc nạp khóa trước.");
        }
        if (keys.getPrivate() == null && (operation == Operation.DECRYPT || operation == Operation.SIGN)) {
            throw new IllegalStateException("Thao tác này cần khóa riêng.");
        }
    }

    private static int inputLength(Operation operation, String input) {
        if (operation == Operation.DECRYPT) {
            try {
                return CryptoSupport.unb64(input).length;
            } catch (IllegalArgumentException ex) {
                // Malformed ciphertext has no binary length.
            }
        }
        return CryptoSupport.utf8(input).length;
    }
}
