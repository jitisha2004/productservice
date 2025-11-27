package dev.jitisha.productservice.services;

import dev.jitisha.productservice.models.Product;
import org.springframework.stereotype.Service;

import java.util.List;
@Service("ProductService")
public interface ProductService{
    public Product getProductById(long id);
    public Product CreateProduct(String title, String description, double price, String imageUrl, String category);
    public List<Product> getallProducts();

}
