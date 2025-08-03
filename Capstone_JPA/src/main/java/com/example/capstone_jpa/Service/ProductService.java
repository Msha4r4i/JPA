package com.example.capstone_jpa.Service;

import com.example.capstone_jpa.Model.MerchantStock;
import com.example.capstone_jpa.Model.Product;
import com.example.capstone_jpa.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final MerchantStockService merchantStockService;

    private final ProductRepository productRepository;

    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    public void addProduct(Product product) {
        productRepository.save(product);
    }

    public Boolean upProduct(Integer id, Product product) {
        Product oldProduct = productRepository.getById(id);
        if (oldProduct == null) {
            return false;
        }
        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setAgeRestricted(product.getAgeRestricted());
        oldProduct.setCategoryId(product.getCategoryId());
        oldProduct.setHasWarranty(product.getHasWarranty());
        productRepository.save(oldProduct);
        return true;
    }

    public Boolean deleteProduct(Integer id) {
        Product product = productRepository.getById(id);
        if (product == null) {
            return false;
        }
        productRepository.delete(product);
        return true;
    }
    public List<Product> getProductsByPriceAndCategory(Double minPrice, Double maxPrice, String categoryId) {
        return productRepository.findByPriceBetweenAndCategoryId(minPrice, maxPrice, categoryId);
    }

    public Boolean applyDiscount(Integer productId) {
        MerchantStock merchantStock = merchantStockService.getByProductId(productId);
        if (merchantStock == null) {
            return false;
        }

        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return false;
        }

        Double price = product.getPrice();
        Integer stock = merchantStock.getStock();

        if (stock > 30) {
            product.setPrice(price * 0.90);
        } else if (stock < 10) {
            product.setPrice(price * 1.05);
        } else {
            return false;
        }

        productRepository.save(product);
        return true;
    }
    public List<Product> getProductsWithWarranty(String categoryId) {
        return productRepository.findByHasWarrantyTrueAndCategoryId(categoryId);
    }
}
