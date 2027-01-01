package wu;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.salt.SaltGenerator;

public class Main {

    public static void main(String[] args) {
        StandardPBEStringEncryptor textEncryptor = new StandardPBEStringEncryptor();
        textEncryptor.setPassword("jasypt");
        textEncryptor.setAlgorithm("PBEWithMD5AndDES");

        String myEncryptedText = textEncryptor.encrypt("4dm1n");

        System.out.println(myEncryptedText);

        String myDecryptedText = textEncryptor.encrypt("rJZcI5F08XyCCbNbxAGfMw==");

        System.out.println(myDecryptedText);
    }
}