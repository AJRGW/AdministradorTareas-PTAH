package com.ptah.ptah.cryptoUtil;

import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class CryptoUtil {
	private String passwordApp = "PTAH-Admin Tareas.1234-.-";
	
	public CryptoUtil() {
		
	}
	
	public SecretKey generateKey(String password) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), "PTAH".getBytes("UTF-8"), 65536, 128);
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] keyBytes = factory.generateSecret(spec).getEncoded();
        return new SecretKeySpec(keyBytes, "AES");
    }
	
	public String encrypt(String data, SecretKey key) throws Exception {
        // Generar IV
        byte[] ivBytes = new byte[16];
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);

        byte[] encryptedBytes = cipher.doFinal(data.getBytes("UTF-8"));

        // Concatenar IV + datos cifrados
        byte[] ivAndEncrypted = new byte[ivBytes.length + encryptedBytes.length];
        System.arraycopy(ivBytes, 0, ivAndEncrypted, 0, ivBytes.length);
        System.arraycopy(encryptedBytes, 0, ivAndEncrypted, ivBytes.length, encryptedBytes.length);

        // Codificar en Base64
        return Base64.getEncoder().encodeToString(ivAndEncrypted);
    }

    public String decrypt(String encryptedData, SecretKey key) throws Exception {
        byte[] ivAndEncrypted = Base64.getDecoder().decode(encryptedData);

        // Extraer IV
        byte[] ivBytes = new byte[16];
        System.arraycopy(ivAndEncrypted, 0, ivBytes, 0, 16);
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

        // Extraer datos cifrados
        int encryptedSize = ivAndEncrypted.length - 16;
        byte[] encryptedBytes = new byte[encryptedSize];
        System.arraycopy(ivAndEncrypted, 16, encryptedBytes, 0, encryptedSize);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);

        byte[] originalBytes = cipher.doFinal(encryptedBytes);
        return new String(originalBytes, "UTF-8");
    }
	
	public String getPassword() {
		return this.passwordApp;
	}
}
