package com.techsolutions;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class CifradorClaves {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int ITERACIONES = 600_000;
    private static final int BYTES_SAL = 16;
    private static final int BITS_HASH = 256;

    private final SecureRandom aleatorio = new SecureRandom();

    public String proteger(char[] clave) {
        byte[] sal = new byte[BYTES_SAL];
        aleatorio.nextBytes(sal);
        Base64.Encoder base64 = Base64.getEncoder();
        return base64.encodeToString(sal) + ":" + base64.encodeToString(derivar(clave, sal));
    }

    public boolean coincide(char[] clave, String almacenada) {
        String[] partes = almacenada.split(":");
        byte[] sal = Base64.getDecoder().decode(partes[0]);
        byte[] esperado = Base64.getDecoder().decode(partes[1]);

        return MessageDigest.isEqual(esperado, derivar(clave, sal));
    }

    private byte[] derivar(char[] clave, byte[] sal) {
        PBEKeySpec especificacion = new PBEKeySpec(clave, sal, ITERACIONES, BITS_HASH);
        try {
            return SecretKeyFactory.getInstance(ALGORITMO)
                    .generateSecret(especificacion)
                    .getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No fue posible proteger la contraseña.", e);
        } finally {
            especificacion.clearPassword();
        }
    }
}