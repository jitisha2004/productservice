package dev.jitisha.productservice.repositories;

import dev.jitisha.productservice.models.Product;
import dev.jitisha.productservice.repositories.Projection.ProductwithIDandTitle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Product save(Product entity);
    Product findById(long id);
    List<Product> findAllBy();
    @Query("select p from Product p where p.category.title=:title and p.id=:id")
    Product getProductwithSpecialIdandtitle(@Param("title")String title,@Param("id")long id);
    @Query(value="select* from product where id=:id and title=:title",nativeQuery = true)

    Product getProductwithSpecialIdandtitleinnativequery(@Param("title")String title,@Param("id")long id);
    @Query("select p from Product p where p.category.title=:title and p.id=:id")
    ProductwithIDandTitle getProductwithSpecialIdandtitle2(@Param("title")String title, @Param("id")long id);
    Page<Product> findByTitleContaining(String title, Pageable Pageable);
}
