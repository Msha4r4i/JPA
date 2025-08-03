package com.example.capstone_jpa.Service;

import com.example.capstone_jpa.Model.Category;
import com.example.capstone_jpa.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository ;


    public List<Category> getAllCategory(){
        return categoryRepository.findAll();
    }
    public void addCategory(Category category){
        categoryRepository.save(category);
    }
    public Boolean upCategory(Integer id , Category category){
        Category oldCategory = categoryRepository.getById(id);
        if (oldCategory == null){
            return false;
        }
        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
        return true;
    }

    public Boolean deleteCategory (Integer id){
        Category category = categoryRepository.getById(id);
        if (category == null){
            return false;
        }
        categoryRepository.delete(category);
        return true;
    }
}
