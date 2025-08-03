package com.example.capstone_jpa.Repository;

import com.example.capstone_jpa.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    List<Product> findByPriceBetweenAndCategoryId(Double minPrice, Double maxPrice, String categoryId);

    List<Product> findByHasWarrantyTrueAndCategoryId(String categoryId);
}
