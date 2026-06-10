package com.crypto.lab4.service;

import com.crypto.lab4.dto.DecryptRequest;
import com.crypto.lab4.dto.EncryptResponse;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Service
public class AesCipherServiceImpl implements BlockCipherService {

    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";

    @Override
    public EncryptResponse encrypt(byte[] data) throws Exception {
        // Генерируем случайный ключ AES (128 бит)
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(128);
        SecretKey key = keyGen.generateKey();

        // Инициализируем шифр
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, key);

        // Получаем случайный вектор инициализации (IV)
        byte[] iv = cipher.getIV();

        // Шифруем данные
        byte[] encryptedData = cipher.doFinal(data);

        return new EncryptResponse(
                Base64.getEncoder().encodeToString(key.getEncoded()),
                Base64.getEncoder().encodeToString(iv),
                Base64.getEncoder().encodeToString(encryptedData)
        );
    }

    @Override
    public byte[] decrypt(DecryptRequest request) throws Exception {
        // Декодируем ключ, IV и данные из Base64
        byte[] keyBytes = Base64.getDecoder().decode(request.keyBase64());
        byte[] ivBytes = Base64.getDecoder().decode(request.ivBase64());
        byte[] encryptedData = Base64.getDecoder().decode(request.encryptedDataBase64());

        // Восстанавливаем спецификации ключа и IV
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, ALGORITHM);
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

        // Инициализируем шифр на расшифрование
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);

        // Расшифровываем
        return cipher.doFinal(encryptedData);
    }
}
