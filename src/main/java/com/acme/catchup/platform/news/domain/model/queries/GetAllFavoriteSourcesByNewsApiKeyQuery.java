package com.acme.catchup.platform.news.domain.model.queries;

public record GetAllFavoriteSourcesByNewsApiKeyQuery(String newsApikey) {

    public GetAllFavoriteSourcesByNewsApiKeyQuery {
        if (newsApikey == null || newsApikey.isBlank()){
            throw new IllegalArgumentException("newsApiKey nust not be null or blank");
        }
    }
}
