package com.vansh.urlshortener.controller;

import com.vansh.urlshortener.entity.UrlMapping;
import com.vansh.urlshortener.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
public class UrlController {

    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    @PostMapping("/shorten")
    public String shortenUrl(@RequestParam String url) {
        String shortCode = service.createShortUrl(url);
        return "http://localhost:8080/" + shortCode;
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> redirect(@PathVariable String code) {
        Optional<UrlMapping> mapping = service.getOriginalUrl(code);

        if (mapping.isPresent()) {
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(mapping.get().getOriginalUrl()))
                    .build();
        }

        return ResponseEntity.notFound().build();
    }
}