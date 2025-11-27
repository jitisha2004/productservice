package dev.jitisha.productservice.controllers;

import dev.jitisha.productservice.dtos.CreateProductRequestDTO;
import dev.jitisha.productservice.dtos.ErrorDTO;
import dev.jitisha.productservice.models.Product;
import dev.jitisha.productservice.services.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    ProductService productService;
    public ProductController(@Qualifier("Product service") ProductService productService) {
        this.productService = productService;
    }
    @PostMapping("/products")
    public Product CreateProduct(@RequestBody  CreateProductRequestDTO productRequestDTO) {
       return productService.CreateProduct(productRequestDTO.getTitle(), productRequestDTO.getDescription(), productRequestDTO.getPrice(), productRequestDTO.getImageUrl(), productRequestDTO.getCategory());
    }
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable("id") long id) {
      return productService.getProductById(id);

    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
         List<Product> responseData=productService.getallProducts();
         ResponseEntity<List<Product>> responseEntity=new ResponseEntity<>(responseData, HttpStatusCode.valueOf(202));
         return responseEntity;
    }
    public void deleteProduct(long id){
 
    }
    @ExceptionHandler({NullPointerException.class})
    public ResponseEntity<ErrorDTO>NullPointerException(){
        ErrorDTO errorDTO=new ErrorDTO();
        errorDTO.setMessage("Error occured");
        ResponseEntity<ErrorDTO> responseEntity=new ResponseEntity<>(errorDTO,HttpStatusCode.valueOf(404));
        return responseEntity;
    }
}
