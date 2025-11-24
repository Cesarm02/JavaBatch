package microservices.JavaBatch.utils;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class EncrypData {

    private static  final String secretKey = "ClaveSecreta1234";

    public String encript(String text) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, IllegalBlockSizeException, BadPaddingException {
        SecretKeySpec key = new SecretKeySpec(secretKey.getBytes(), "AES") ;
        Cipher encriptor = Cipher.getInstance("AES/ECB/PKCS5Padding");
        encriptor.init(Cipher.ENCRYPT_MODE, key);
        byte[] textEncripted  = encriptor.doFinal(text.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(textEncripted);

    }

}