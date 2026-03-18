package com.url.shortener.controller;

import com.url.shortener.service.UrlMappingService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@AllArgsConstructor

public class RedirectController {

    private UrlMappingService service;

    @GetMapping("/{shortCode}")
    public RedirectView redirect(@PathVariable String shortCode) {

        String originalUrl = service.getOriginalUrl(shortCode);
        return new RedirectView(originalUrl);
    }
}
