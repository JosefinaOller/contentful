package com.mobydigital.academy.contentful.service;

import com.contentful.java.cda.CDAArray;
import com.contentful.java.cda.CDAAsset;
import com.contentful.java.cda.CDAClient;
import com.contentful.java.cda.CDAEntry;
import com.mobydigital.academy.contentful.dto.NewsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class ContentfulService {

    private final CDAClient client;

    private static final Logger logger = Logger.getLogger(ContentfulService.class.getName());

    @Autowired
    public ContentfulService(CDAClient client) {
        this.client = client;
    }

    /**
     * Mapea un objeto CDAEntry (la respuesta cruda de Contentful)
     * a un objeto NewsDto (el modelo limpio para la API).
     * @param entry La entrada CDA de la noticia.
     * @return NewsDto con los campos relevantes.
     */
    private NewsDto mapEntryToDto(CDAEntry entry) {

        String title = entry.getField("title");
        Boolean active = entry.getField("is_active");
        CDAAsset imageAsset = entry.getField("image");
        String imageUrl = null;

        if (imageAsset != null) {
            imageUrl = imageAsset.url();
        }
        String entryId = entry.id();
        return new NewsDto(title, active, imageUrl, entryId);
    }

    /**
     * Obtiene todas las entradas del Content Type 'news', las cachea
     * y las mapea a una lista de NewsDto.
     * @return List<NewsDto> con todas las novedades publicadas.
     */

    @Cacheable("news")
    public List<NewsDto> getNews() {
        CDAArray newsArray = client.fetch(CDAEntry.class)
                .withContentType("news")
                .all();
        // 1. Convertir CDAArray a Stream de objetos.
        // 2. Mapear cada objeto a CDAEntry (para mantener la tipificación).
        // 3. Mapear cada CDAEntry a NewsDto usando el método auxiliar.
        // 4. Recolectar como List<NewsDto>.
        return newsArray.entries().values().stream()
                .map(item -> (CDAEntry) item)
                .map(this::mapEntryToDto)
                .collect(Collectors.toList());
    }

    @CacheEvict(value = "news", allEntries = true) //es para limpiar la caché
    public void evictNewsCache(){
        logger.info("Cache de novedades invalidada por webhook.");
    }
}
