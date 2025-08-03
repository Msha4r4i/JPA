package com.example.capstone_jpa.Controller;

import com.example.capstone_jpa.Api.Api;
import com.example.capstone_jpa.Model.User;
import com.example.capstone_jpa.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUser(){
        return ResponseEntity.status(200).body(userService.getAllUser());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new Api("done"));
    }

    @PutMapping("/up/{id}")
    public ResponseEntity<?> upUser(@PathVariable Integer id, @Valid @RequestBody User user, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean upUser = userService.upUser(id, user);
        if (upUser){
            return ResponseEntity.status(200).body(new Api("done"));
        }
        return ResponseEntity.status(400).body(new Api("id not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        Boolean deleteUser = userService.deleteUser(id);
        if (deleteUser){
            return ResponseEntity.status(200).body(new Api("done"));
        }
        return ResponseEntity.status(400).body(new Api("id not found"));
    }

    @GetMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable Integer userId, @PathVariable Integer productId, @PathVariable Integer merchantId) {
        String result = userService.buyProduct(userId, productId, merchantId);

        if (result.equals("Purchase successful")) {
            return ResponseEntity.status(200).body(new Api(result));
        }
        return ResponseEntity.status(400).body(new Api(result));
    }
    @GetMapping("/get/revenue")
    public ResponseEntity<?> getTotalRevenue(){
        double revenue = userService.getTotalRevenue();
        return ResponseEntity.status(200).body(new Api("total revenue: " + revenue));
    }
}
