package com.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.springboot.entity.Category;
import com.springboot.repository.CategoryRepository;
import com.springboot.repository.VideoRepository;

@Service
public class CategoryService {

    @Autowired 
    private CategoryRepository categoryRepository;

    @Autowired 
    private VideoRepository videoRepository;

    // Category အားလုံးကို ပြန်ထုတ်ပေးခြင်း (Dashboard List အတွက်)
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // ၁။ Category အသစ်ထည့်ခြင်း (Add)
    public Category addCategory(String name) {
        Category category = new Category();
        category.setName(name);
        return categoryRepository.save(category);
    }

    // ၂။ Category နာမည်ပြင်ခြင်း (Rename)
    public Category renameCategory(Integer id, String newName) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
        category.setName(newName);
        return categoryRepository.save(category);
    }

    // ၃။ Category ဖျက်ခြင်း (Drop/Delete)
    @Transactional
    public void deleteCategory(Integer id) {
        // အရင်ဆုံး Video Table ထဲမှာ ဒီ Category ID သုံးထားတာတွေကို NULL အရင်လိုက်ပြောင်းမယ်
        videoRepository.setCategoryToNull(id);
        
        // ပြီးမှ Category ကို အပြီးဖျက်မယ်
        categoryRepository.deleteById(id);
    }

    // Dashboard Stats အတွက် Category အရေအတွက် ရေတွက်ခြင်း
    public long countAllCategories() {
        return categoryRepository.count();
    }
}