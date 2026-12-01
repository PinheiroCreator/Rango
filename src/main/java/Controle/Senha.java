package Controle;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

final class Senha {

    private static final int ITERACOES = 600_000;
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private Senha() {
    }

    static String proteger(char[] senha) throws GeneralSecurityException {
        byte[] sal = new byte[16];
        ALEATORIO.nextBytes(sal);
        return Base64.getEncoder().encodeToString(sal) + ":"
                + Base64.getEncoder().encodeToString(calcular(senha, sal));
    }

    static boolean confere(char[] senha, String registro) throws GeneralSecurityException {
        if (registro == null) {
            return false;
        }
        String[] partes = registro.split(":", 2);
        byte[] sal = Base64.getDecoder().decode(partes[0]);
        byte[] esperado = Base64.getDecoder().decode(partes[1]);
        return MessageDigest.isEqual(esperado, calcular(senha, sal));
    }

    private static byte[] calcular(char[] senha, byte[] sal) throws GeneralSecurityException {
        PBEKeySpec dados = new PBEKeySpec(senha, sal, ITERACOES, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(dados).getEncoded();
        } finally {
            dados.clearPassword();
        }
    }
}
