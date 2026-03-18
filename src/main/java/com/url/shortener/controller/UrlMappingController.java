package com.url.shortener.controller;


import com.url.shortener.DTO.UrlRequest;
import com.url.shortener.service.UrlMappingService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/urls")
@AllArgsConstructor
public class UrlMappingController {

    private UrlMappingService service;


    @PostMapping("shorten")
    public ResponseEntity<String> createShortUrl(@RequestBody UrlRequest request){
        return new ResponseEntity<>(service.createShortUrl(request.getOriginalUrl()), HttpStatus.OK);

    }

}
