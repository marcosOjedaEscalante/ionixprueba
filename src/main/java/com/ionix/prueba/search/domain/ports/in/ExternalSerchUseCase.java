package com.ionix.prueba.search.domain.ports.in;

import com.ionix.prueba.search.domain.model.SearchResponse;

public interface ExternalSerchUseCase {
    SearchResponse executeSearch(String param);
}
