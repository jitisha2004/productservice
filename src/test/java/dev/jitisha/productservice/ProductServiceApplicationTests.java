package dev.jitisha.productservice;

import dev.jitisha.productservice.models.Category;
import dev.jitisha.productservice.models.Product;
import dev.jitisha.productservice.repositories.CategoryRepository;
import dev.jitisha.productservice.repositories.ProductRepository;
import dev.jitisha.productservice.repositories.Projection.ProductwithIDandTitle;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ProductServiceApplicationTests {
   //@Autowired
  // ProductRepository productRepository;
  // @Autowired
   //CategoryRepository categoryRepository;

    //@Test
    //void contextLoads() {
    }
    //@Test
    //public void testProduct(){
      //  Product product=productRepository.getProductwithSpecialIdandtitle("iphone12",2);
        //System.out.println(product.getTitle());
    //}
    //@Test
    //public void testProduct2(){
      //  ProductwithIDandTitle product=productRepository.getProductwithSpecialIdandtitle2("iphone12",2);
        //System.out.println(product.getTitle());
        //System.out.println(product.getId());
    //}
    //@Test
    //public void FetchTypes(){
      //  Category category=categoryRepository.findByTitle("Electronics");
        //System.out.println(category.getProducts());

    //}
    //@Test
    //@Transactional
    //public void nplusproblem(){
        //Get all cats and for each cat get the product and
        //print title of each product
      //  List<Category> categories=categoryRepository.findAll();
        //for(Category category:categories){
          //  System.out.println("Category: " + category.getTitle());
            //for(Product product:category.getProducts()){
              //  System.out.println(product.getTitle());
            //}
        //}
    //}

//}
