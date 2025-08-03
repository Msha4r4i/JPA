package com.example.capstone_jpa.Controller;

import com.example.capstone_jpa.Api.Api;
import com.example.capstone_jpa.Model.Product;
import com.example.capstone_jpa.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProducts() {
        return ResponseEntity.status(200).body(productService.getAllProduct());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        productService.addProduct(product);
        return ResponseEntity.status(200).body(new Api("done"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id, @Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean isUpdated = productService.upProduct(id, product);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new Api("done"));
        }
        return ResponseEntity.status(400).body(new Api("Id not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id) {
        Boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new Api("done"));
        }
        return ResponseEntity.status(400).body(new Api("Id not found"));
    }
    @GetMapping("/get/price-category/{minPrice}/{maxPrice}/{categoryId}")
    public ResponseEntity<?> getProductsByPriceAndCategory(@PathVariable Double minPrice ,@PathVariable Double maxPrice, @PathVariable String categoryId) {
        List<Product> result = productService.getProductsByPriceAndCategory(minPrice, maxPrice, categoryId);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new Api("No products found for this category in this price range"));
        }
        return ResponseEntity.status(200).body(result);
    }
    @PostMapping("/discount/{productId}")
    public ResponseEntity<?> applyDiscount(@PathVariable Integer productId) {
        Boolean updated = productService.applyDiscount(productId);
        if (updated) {
            return ResponseEntity.status(200).body(new Api("Discount applied successfully"));
        }
        return ResponseEntity.status(400).body(new Api("No discount applied. Either product not found or stock in neutral range."));
    }
    @GetMapping("/get/warranty/category/{categoryId}")
    public ResponseEntity<?> getProductsWithWarrantyByCategory(@PathVariable String categoryId) {
        List<Product> result = productService.getProductsWithWarranty(categoryId);
        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new Api("No products with warranty found in this category"));
        }
        return ResponseEntity.status(200).body(result);
    }
}