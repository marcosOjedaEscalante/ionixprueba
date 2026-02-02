package com.ionix.prueba.search.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class SearchResponse {
    private int responseCode;
    private String description;
    private long elapsedTime;
    private SearchResult result;

    @Data @AllArgsConstructor
    public static class SearchResult {
        private int registerCount;
    }
}
