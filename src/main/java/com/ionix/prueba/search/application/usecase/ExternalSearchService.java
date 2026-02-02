package com.ionix.prueba.search.application.usecase;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

import com.ionix.prueba.search.domain.model.SearchResponse;
import com.ionix.prueba.search.domain.ports.in.ExternalSerchUseCase;
import com.ionix.prueba.search.domain.ports.out.ExternalServicePort;

public class ExternalSearchService implements ExternalSerchUseCase{

    private final ExternalServicePort externalServicePort;
    private final String DES_KEY = "ionix123456";

    public ExternalSearchService(ExternalServicePort externalServicePort) {
        this.externalServicePort = externalServicePort;
    }

    @Override
    public SearchResponse executeSearch(String param) {
        long startTime = System.currentTimeMillis();
        
        try {
            String encrypted = encryptDES(param);
            int count = externalServicePort.getRegisterCount(encrypted);
            long elapsedTime = System.currentTimeMillis() - startTime;
            return new SearchResponse(0, "OK", elapsedTime, new SearchResponse.SearchResult(count));
        } catch (Exception e) {
            throw new RuntimeException("Error en el proceso de búsqueda externa");
        }
    }

    private String encryptDES(String data) throws Exception {
        DESKeySpec keySpec = new DESKeySpec(DES_KEY.getBytes(StandardCharsets.UTF_8));
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        SecretKey key = keyFactory.generateSecret(keySpec);
        
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        
        byte[] encryptedBytes = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

}
