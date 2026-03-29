package com.springboot.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.springboot.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    
    // ၁။ Category နာမည်နဲ့ ရှာဖို့ (Rename logic မှာ သုံးနိုင်ပါတယ်)
    Optional<Category> findByName(String name);

    // ၂။ Category နာမည် ရှိပြီးသားလား စစ်ဖို့ (Add category logic မှာ သုံးပါတယ်)
    boolean existsByName(String name);
    
    // ၃။ Dashboard မှာ အရေအတွက်ပြဖို့
    long count();
}