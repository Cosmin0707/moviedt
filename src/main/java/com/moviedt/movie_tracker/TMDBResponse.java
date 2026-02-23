package com.moviedt.movie_tracker;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record TMDBResponse(
        int page,
        List<MovieDTO> results,
        @JsonProperty("total_pages") int totalPages,
        @JsonProperty("total_results") int totalResults
) {}
