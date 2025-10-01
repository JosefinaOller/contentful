package com.mobydigital.academy.contentful.controller;

import com.mobydigital.academy.contentful.dto.NewsDto;
import com.mobydigital.academy.contentful.service.ContentfulService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ContentfulController {

    private final ContentfulService service;

    @Autowired
    public ContentfulController(ContentfulService service) {
        this.service = service;
    }

    @GetMapping("/api/content/news")
    public ResponseEntity<List<NewsDto>> getNews(){
        List<NewsDto> news = service.getNews();
        if (news!=null && !news.isEmpty()){
            return ResponseEntity.ok(news);
        }
        else {
            return ResponseEntity.noContent().build();
        }
    }
}
