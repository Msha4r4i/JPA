package com.example.capstone_jpa.Controller;

import com.example.capstone_jpa.Api.Api;
import com.example.capstone_jpa.Model.Category;
import com.example.capstone_jpa.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCategory(){
        return ResponseEntity.status(200).body(categoryService.getAllCategory());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addCategory (@Valid @RequestBody Category category , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new Api("done"));
    }

    @PutMapping("/up/{id}")
    public ResponseEntity<?> upCategory (@PathVariable Integer id , @Valid @RequestBody Category category , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean upCategory = categoryService.upCategory(id, category);
        if (upCategory){
            return ResponseEntity.status(200).body(new Api("done"));
        } return ResponseEntity.status(400).body(new Api("id not found"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id){
        Boolean deleteCategory = categoryService.deleteCategory(id);
        if (deleteCategory){
            return ResponseEntity.status(200).body(new Api("done"));
        } return ResponseEntity.status(400).body(new Api("id not found "));
    }

}
