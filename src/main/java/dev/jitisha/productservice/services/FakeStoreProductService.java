package dev.jitisha.productservice.services;

import dev.jitisha.productservice.dtos.FakeStoreProductDTO;
import dev.jitisha.productservice.models.Category;
import dev.jitisha.productservice.models.Product;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("FakeStoreProductService")

public class FakeStoreProductService implements ProductService {
   private RestTemplate restTemplate;
   private RedisTemplate<String,Object> redisTemplate;
    public FakeStoreProductService(RestTemplate restTemplate,RedisTemplate <String,Object>redisTemplate) {
        this.restTemplate = restTemplate;
        this.redisTemplate = redisTemplate;
    }
    @Override
    public Product getProductById(long id){
       // FakeStoreProductDTO productDTO = restTemplate.getForObject("https://fakestoreapi.com/products/" + id, FakeStoreProductDTO.class);
        Product productfromCache = (Product) redisTemplate.opsForValue().get(String.valueOf(id));
        if(productfromCache!=null){
            return productfromCache;
        }
        ResponseEntity<FakeStoreProductDTO> responseEntity = restTemplate.getForEntity("https://fakestoreapi.com/products/" + id, FakeStoreProductDTO.class);
        FakeStoreProductDTO productDTO = responseEntity.getBody();
        Product product = new Product();
        product.setId(productDTO.getId());
        product.setTitle(productDTO.getTitle());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setImageUrl(productDTO.getImageUrl());
        Category category = new Category();               // 🆕 create Category object
        category.setTitle(productDTO.getCategory());       // ✅ set the category name string into it
        product.setCategory(category);
        redisTemplate.opsForValue().set(String.valueOf(id),product);
        return product;
    }
    @Override
    public Product CreateProduct(String title, String description, double price, String imageUrl, String category){
        FakeStoreProductDTO productDTO = new FakeStoreProductDTO();
        productDTO.setTitle(title);
        productDTO.setDescription(description);
        productDTO.setPrice(price);
        productDTO.setImageUrl(imageUrl);
        productDTO.setCategory(category);
        FakeStoreProductDTO response = restTemplate.postForObject("https://fakestoreapi.com/products", productDTO, FakeStoreProductDTO.class);
        return response.toproduct();
    }
    @Override
    public List<Product> getallProducts(){
        FakeStoreProductDTO[] productDTOArray = restTemplate.getForObject("https://fakestoreapi.com/products", FakeStoreProductDTO[].class);
         List<Product> products=new ArrayList<>();
         for(FakeStoreProductDTO productDTO:productDTOArray){
             products.add(productDTO.toproduct());
         }
         return products;
    }

}
