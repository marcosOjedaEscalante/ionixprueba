package com.ionix.prueba.search.infrastructure.adapters.in.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ionix.prueba.search.domain.model.SearchResponse;
import com.ionix.prueba.search.domain.ports.in.ExternalSerchUseCase;

@RestController
@RequestMapping("/api/external")
public class ExternalSearchController {
    
    private final ExternalSerchUseCase useCase;

    public ExternalSearchController(ExternalSerchUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/search")
    public ResponseEntity<SearchResponse> search(@RequestParam String param) {
        return ResponseEntity.ok(useCase.executeSearch(param));
    }
}
