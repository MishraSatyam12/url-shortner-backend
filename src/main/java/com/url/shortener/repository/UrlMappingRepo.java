package com.url.shortener.repository;

import com.url.shortener.dto.Url;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlMappingRepo extends JpaRepository<Url,Long> {
   Optional <Url> findByShortUrl(String shortUrl );


}
