package com.ionix.prueba.search.infrastructure.adapters.out.external;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.ionix.prueba.search.domain.ports.out.ExternalServicePort;

@Component
public class MockarooAdapter implements ExternalServicePort {

    private final RestTemplate restTemplate;

    public MockarooAdapter(RestTemplate restTemplate) { // Inyección por constructor
        this.restTemplate = restTemplate;
    }

    @Override
    public int getRegisterCount(String encryptedParam) {
        String encodedParam = URLEncoder.encode(encryptedParam, StandardCharsets.UTF_8);
        String url = "https://my.api.mockaroo.com" + encodedParam;
        
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-Key", "f2f719e0");
        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            // Usamos ParameterizedTypeReference para que Jackson sepa que esperamos una Lista de Mapas
            ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                url, 
                HttpMethod.GET, 
                entity, 
                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
            );
            
            return (response.getBody() != null) ? response.getBody().size() : 0;
        } catch (Exception e) {
            // Si la API devuelve un error 400 o 500, capturamos el log para debug
            System.err.println("Error llamando a Mockaroo: " + e.getMessage());
            return 0; 
        }
    }
}
