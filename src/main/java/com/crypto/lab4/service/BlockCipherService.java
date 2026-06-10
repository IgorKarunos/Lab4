package com.crypto.lab4.service;

import com.crypto.lab4.dto.DecryptRequest;
import com.crypto.lab4.dto.EncryptResponse;

public interface BlockCipherService {
    EncryptResponse encrypt(byte[] data) throws Exception;

    byte[] decrypt(DecryptRequest request) throws Exception;
}
