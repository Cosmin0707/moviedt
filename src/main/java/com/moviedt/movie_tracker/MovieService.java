package com.moviedt.movie_tracker;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class MovieService {

    private final WebClient webClient;

    public MovieService(WebClient tmdbWebClient) {
        this.webClient = tmdbWebClient;
    }

    public Mono<TMDBResponse> searchMovie(String query) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search/movie")
                        .queryParam("query", query)
                        .build())
                .retrieve()
                .bodyToMono(TMDBResponse.class);
    }
}
