package dev.jitisha.productservice.controllers;

import dev.jitisha.productservice.dtos.SearchRequestDto;
import dev.jitisha.productservice.models.Product;
import dev.jitisha.productservice.services.SearchService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SearchController {
    private SearchService searchService;
    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }
    @PostMapping("/search")
    public Page<Product> searchProduct(@RequestBody SearchRequestDto searchRequestDto)
    {
        return searchService.search(searchRequestDto.getQuery(),searchRequestDto.getPageNumber(),searchRequestDto.getPageSize());
    }
}
