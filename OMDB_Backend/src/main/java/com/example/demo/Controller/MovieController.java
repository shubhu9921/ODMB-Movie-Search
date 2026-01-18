package com.example.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.OmdbService;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "http://localhost:3000")
public class MovieController {

    private final OmdbService omdbService;

    public MovieController(OmdbService omdbService) {
        this.omdbService = omdbService;
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchMovies(
            @RequestParam String title,
            @RequestParam(defaultValue = "1") int page) {
        return ResponseEntity.ok(omdbService.searchMovies(title, page));
    }

    @GetMapping("/{imdbId}")
    public ResponseEntity<?> getMovieDetails(@PathVariable String imdbId) {
        return ResponseEntity.ok(omdbService.getMovieDetails(imdbId));
    }
}
