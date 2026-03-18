package com.url.shortener.service;

import com.url.shortener.dto.Url;
import com.url.shortener.repository.UrlMappingRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@AllArgsConstructor
public class UrlMappingService {

    private UrlMappingRepo repo;
    public String createShortUrl(String originalUrl){
        String shortUrl = generateShortUrl();
        Url urlMapping=new Url();

        urlMapping.setOriginalUrl(originalUrl);
        urlMapping.setShortUrl(shortUrl);

       repo.save(urlMapping);
        return shortUrl;




    }
    public String getOriginalUrl(String shortCode) {
        return repo.findByShortUrl(shortCode)
                .map(Url::getOriginalUrl)
                .orElseThrow(() -> new RuntimeException("URL not found"));
    }
    private String generateShortUrl(){
        String characters="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        Random random=new Random();
        StringBuilder shortUrl=new StringBuilder(8);
        for(int i=0;i<8;i++){
            shortUrl.append(characters.charAt(random.nextInt(characters.length())));
        }
        return shortUrl.toString();

    }

}
