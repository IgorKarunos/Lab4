package com.crypto.lab4.dto;

public record EncryptResponse(String keyBase64, String ivBase64, String encryptedDataBase64) {
}
