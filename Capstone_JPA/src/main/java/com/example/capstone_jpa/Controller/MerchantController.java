package com.example.capstone_jpa.Controller;

import com.example.capstone_jpa.Api.Api;
import com.example.capstone_jpa.Model.Merchant;
import com.example.capstone_jpa.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchant (){
        return ResponseEntity.status(200).body(merchantService.getAllMerchant());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addMerchant (@Valid @RequestBody Merchant merchant , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new Api("done"));
    }
    @PutMapping("/up/{id}")
    public ResponseEntity<?> upMerchant (@PathVariable Integer id , @Valid @RequestBody Merchant merchant , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean upMerchant = merchantService.upMerchant(id, merchant);
        if (upMerchant){
            return ResponseEntity.status(200).body(new Api("done"));
        } return ResponseEntity.status(400).body(new Api("Id not found"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable Integer id){
        Boolean deleteMerchant = merchantService.deleteMerchant(id);
        if (deleteMerchant){
            return ResponseEntity.status(200).body(new Api("done"));
        } return ResponseEntity.status(400).body(new Api("Id not found"));
    }
}
