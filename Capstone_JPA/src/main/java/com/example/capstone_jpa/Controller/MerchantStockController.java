package com.example.capstone_jpa.Controller;

import com.example.capstone_jpa.Api.Api;
import com.example.capstone_jpa.Model.MerchantStock;
import com.example.capstone_jpa.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchantStock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStock(){
        return ResponseEntity.status(200).body(merchantStockService.getAllMerchantStock());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@Valid @RequestBody MerchantStock merchantStock, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        merchantStockService.addMerchantStock(merchantStock);
        return ResponseEntity.status(200).body(new Api("done"));
    }

    @PutMapping("/up/{id}")
    public ResponseEntity<?> upMerchantStock(@PathVariable Integer id, @Valid @RequestBody MerchantStock merchantStock, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean isUpdated = merchantStockService.upMerchantStock(id, merchantStock);
        if (isUpdated){
            return ResponseEntity.status(200).body(new Api("done"));
        }
        return ResponseEntity.status(400).body(new Api("id not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable Integer id){
        Boolean isDeleted = merchantStockService.deleteMerchantStock(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new Api("done"));
        }
        return ResponseEntity.status(400).body(new Api("id not found"));
    }

    @PostMapping("/up/stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStook(@PathVariable Integer productId , @PathVariable Integer merchantId , @PathVariable Integer amount){
        Boolean isUpdated = merchantStockService.addStock(productId,merchantId,amount);
        if (isUpdated){
            return ResponseEntity.status(200).body(new Api("done"));
        } return ResponseEntity.status(400).body(new Api("Product or Merchant not found"));
    }

}