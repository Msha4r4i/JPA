package com.example.capstone_jpa.Service;

import com.example.capstone_jpa.Model.MerchantStock;
import com.example.capstone_jpa.Model.Product;
import com.example.capstone_jpa.Model.User;
import com.example.capstone_jpa.Repository.MerchantStockRepository;
import com.example.capstone_jpa.Repository.ProductRepository;
import com.example.capstone_jpa.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final MerchantStockRepository merchantStockRepository;

    public List<User> getAllUser (){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }
    public Boolean upUser (Integer id , User user){
        User oldUser = userRepository.getById(id);
        if (oldUser == null){
            return false;
        }
        oldUser.setAge(user.getAge());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());
        oldUser.setEmail(user.getEmail());
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setTotalSpent(user.getTotalSpent());
        userRepository.save(oldUser);
        return true;
    }
    public Boolean deleteUser(Integer id){
        User user = userRepository.getById(id);
        if (user == null){
            return false;
        }
        userRepository.delete(user);
        return true;
    }

    public String buyProduct(Integer userId, Integer productId, Integer merchantId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return "User not found";
        }

        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return "Product not found";
        }

        if (product.getAgeRestricted() && user.getAge() < 18) {
            return "You must be over 18 to purchase the product.";
        }

        MerchantStock merchantStock = merchantStockRepository.findByProductIdAndMerchantId(productId, merchantId);
        if (merchantStock == null) {
            return "No merchant stock found for product and merchant";
        }

        if (merchantStock.getStock() <= 0) {
            return "Product is out of stock";
        }

        if (user.getBalance() < product.getPrice()) {
            return "Insufficient balance";
        }

        merchantStock.setStock(merchantStock.getStock() - 1);
        user.setBalance(user.getBalance() - product.getPrice());
        user.setTotalSpent(user.getTotalSpent() + product.getPrice());

        merchantStockRepository.save(merchantStock);
        userRepository.save(user);

        return "Purchase successful";
    }
    public double getTotalRevenue() {
        List<User> users = userRepository.findAll();
        double total = 0;
        for (User user : users) {
            total += user.getTotalSpent();
        }
        return total;
    }
}
