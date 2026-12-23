package com.electrostock.repo;
import com.electrostock.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
public interface ProductRepository extends JpaRepository<Product,Long>{
 @Query("select coalesce(sum(p.shopQuantity),0) + coalesce(sum(p.godownQuantity),0) from Product p") Long totalUnits();
}
