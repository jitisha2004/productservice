package dev.jitisha.productservice.services;

import dev.jitisha.productservice.models.Category;
import dev.jitisha.productservice.models.Product;
import dev.jitisha.productservice.repositories.CategoryRepository;
import dev.jitisha.productservice.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service("Product service")
public class SelfProductservice implements ProductService{
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;
    public SelfProductservice(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }
    @Override
    public Product getProductById(long id) {
        return productRepository.findById(id);
    }
    @Override
    public Product CreateProduct(String title, String description, double price, String imageUrl, String category) {
        Product product = new Product();
        product.setTitle(title);
        product.setDescription(description);
        product.setPrice(price);
        product.setImageUrl(imageUrl);
        Category catfromdatabase = categoryRepository.findByTitle(category);
        if(catfromdatabase==null){
            Category category1 = new Category();
            category1.setTitle(category);
            categoryRepository.save(category1);
        }
        product.setCategory(catfromdatabase);

        return productRepository.save(product);
    }
    @Override
    public List <Product> getallProducts() {
        return productRepository.findAll();
    }

}
