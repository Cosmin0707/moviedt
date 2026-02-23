package com.moviedt.movie_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class MovieTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MovieTrackerApplication.class, args);
	}

}
