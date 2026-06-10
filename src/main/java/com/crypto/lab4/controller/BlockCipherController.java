package com.crypto.lab4.controller;

import com.crypto.lab4.dto.DecryptRequest;
import com.crypto.lab4.dto.EncryptResponse;
import com.crypto.lab4.service.BlockCipherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/block")
@RequiredArgsConstructor
public class BlockCipherController {

    private final BlockCipherService cipherService;

    @PostMapping("/encrypt")
    public ResponseEntity<EncryptResponse> encrypt(@RequestParam("file") MultipartFile file) throws Exception {
        byte[] data = file.getBytes();
        EncryptResponse response = cipherService.encrypt(data);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/decrypt")
    public ResponseEntity<byte[]> decrypt(@RequestBody DecryptRequest request) throws Exception {
        byte[] decryptedData = cipherService.decrypt(request);

        // Определяем тип контента для ответа
        String contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
        String filename = "decrypted_file.bin";

        // если данные читаются как UTF-8 текст, отдаем как текст
        try {
            new String(decryptedData, StandardCharsets.UTF_8);
            contentType = MediaType.TEXT_PLAIN_VALUE;
            filename = "decrypted_file.txt";
        } catch (Exception ignored) {
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType(contentType))
                .body(decryptedData);
    }
}
