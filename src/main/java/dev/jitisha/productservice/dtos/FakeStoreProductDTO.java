package dev.jitisha.productservice.dtos;

import dev.jitisha.productservice.models.Category;
import dev.jitisha.productservice.models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductDTO {
    private long id;
    private String title;
    private String description;
    private double price;
    private String imageUrl;
    private String category;
    public Product toproduct(){
        Product product = new Product();
        product.setId(getId());
        product.setTitle(getTitle());
        product.setDescription(getDescription());
        product.setPrice(getPrice());
        product.setImageUrl(getImageUrl());
        Category category = new Category();               // 🆕 create Category object
        category.setTitle(getCategory());       // ✅ set the category name string into it
        product.setCategory(category);
        return product;
    }
}
