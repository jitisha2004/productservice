package dev.jitisha.productservice.services;

import dev.jitisha.productservice.models.Product;
import dev.jitisha.productservice.repositories.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service("Search Service")
public class SearchService {
    private ProductRepository productRepository;
    public SearchService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public Page<Product> search(String query, int pageNumber, int pageSize){
        Sort sort= Sort.by("title").ascending().and(Sort.by("id").descending());
        Pageable pageable = PageRequest.of(pageNumber, pageSize,sort);
        return productRepository.findByTitleContaining(query, pageable);
    }
}
