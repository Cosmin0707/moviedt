package com.moviedt.movie_tracker;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class TMDBConfig {

    @Value("${tmdb.api.base-url}")
    private String baseUrl;
    @Value("${tmdb.api.key}")
    private String apiKey;

    @Bean
    public WebClient tmdbWebClient() {
        return WebClient.builder()
                .baseUrl(baseUrl)
                .filter((request, next) -> {
                    String urlWithKey = request.url().toString() +
                            (request.url().getQuery() == null ? "?" : "&") +
                            "api_key=" + apiKey;

                    return next.exchange(org.springframework.web.reactive.function.client.ClientRequest.from(request).url(java.net.URI.create(urlWithKey)).build());
                })
                .build();
    }
}
