package com.mobydigital.academy.contentful.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mobydigital.academy.contentful.service.ContentfulService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/contentful/webhook")
public class WebhookController {

    private final ContentfulService contentfulService;
    private static final Logger logger = Logger.getLogger(WebhookController.class.getName());

    @Autowired
    public WebhookController(ContentfulService contentfulService) {
        this.contentfulService = contentfulService;
    }

    @PostMapping
    public ResponseEntity<String> handleContentfulWebhook(
            @RequestHeader("X-Contentful-Topic") String topic) {

        if (topic.equals("ContentManagement.Entry.publish")) {
            logger.info("-> PUBLICADA: Una nueva novedad ha sido publicada.");
        } else if (topic.equals("ContentManagement.Entry.unpublish")) {
            logger.info("-> DESPUBLICADA: Una novedad ha dejado de ser publicada.");
        }
        if (topic.startsWith("ContentManagement.Entry.")) {
            contentfulService.evictNewsCache();
        }
        logger.info("Webhook procesado con exito.");
        return ResponseEntity.ok("Webhook recibido con exito.");
    }
}