package com.crypto.lab4.dto;

public record DecryptRequest(String encryptedDataBase64, String keyBase64, String ivBase64) {
}
