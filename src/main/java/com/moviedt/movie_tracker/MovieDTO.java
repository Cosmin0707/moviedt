package com.moviedt.movie_tracker;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MovieDTO(
        Long id,
        String title,
        String overview,
        @JsonProperty("poster_path") String posterPath,
        @JsonProperty("release_date") String releaseDate,
        @JsonProperty("vote_average") double voteAverage
) {}
