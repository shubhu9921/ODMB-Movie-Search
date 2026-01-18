package com.example.demo.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class OmdbService {

    // Inject base URL and API key from application.properties or environment variables
    @Value("${omdb.api.url}")
    private String omdbUrl;

    private String apiKey = "f615d7e0";


    private final RestTemplate restTemplate = new RestTemplate();

    // Confirm key and URL on startup
    @PostConstruct
    public void init() {
        System.out.println(">>> OMDB API Key = [" + apiKey + "]");
        System.out.println(">>> API Key length = " + (apiKey == null ? 0 : apiKey.length()));
        System.out.println(">>> OMDB Base URL = " + omdbUrl);
    }


    // Search movies with caching
    @Cacheable(
        value = "searchCache",
        key = "#title + '_' + #page",
        unless = "#result == null || #result['Response'] == 'False'"
    )
    public Object searchMovies(String title, int page) {
        try {
            String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);
            String url = String.format("%s?s=%s&page=%d&apikey=%s", omdbUrl, encodedTitle, page, apiKey);
            System.out.println("Calling OMDB: " + url);

            ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.err.println("OMDB API call failed: " + e.getStatusCode());
            System.err.println("Response Body: " + e.getResponseBodyAsString());
            return Map.of("Response", "False", "Error", "OMDB API Error: " + e.getStatusCode());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            return Map.of("Response", "False", "Error", "Unexpected Error");
        }
    }

    // Get movie details by IMDb ID with caching
    @Cacheable(
        value = "detailsCache",
        key = "#imdbId",
        unless = "#result == null || #result['Response'] == 'False'"
    )
    public Object getMovieDetails(String imdbId) {
        try {
            String url = String.format("%s?i=%s&plot=full&apikey=%s", omdbUrl, imdbId, apiKey);
            System.out.println("Calling OMDB: " + url);

            ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.err.println("OMDB API call failed: " + e.getStatusCode());
            System.err.println("Response Body: " + e.getResponseBodyAsString());
            return Map.of("Response", "False", "Error", "OMDB API Error: " + e.getStatusCode());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            return Map.of("Response", "False", "Error", "Unexpected Error");
        }
    }
}
