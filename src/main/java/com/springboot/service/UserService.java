package com.springboot.service;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.springboot.dto.UserRegisterRequest;
import com.springboot.entity.User;
import com.springboot.repository.UserRepository;

@Service
public class UserService {
    @Autowired private UserRepository userRepository;
    @Autowired private FileStorageService fileStorageService;

    public User registerUser(UserRegisterRequest request, MultipartFile image) throws IOException {
        User user = new User();
        user.setName(request.getName());
        user.setDisplayName(request.getDisplayName());
        user.setEmail(request.getEmail());
        
        // Security မသုံးတော့တဲ့အတွက် Password ကို encrypt မလုပ်ဘဲ တိုက်ရိုက်သိမ်းပါမယ်
        user.setPassword(request.getPassword()); 
        user.setRole("ROLE_USER");
        user.setBanned(false);

        if (image != null && !image.isEmpty()) {
            String fileName = fileStorageService.storeFile(image, "profiles");
            user.setProfileImage(fileName);
        } else {
            user.setProfileImage(null);
        }
        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            
            // Password ကို ရိုးရိုးစာသားအတိုင်း တိုက်ရိုက်ယှဉ်စစ်ပါတယ်
            if (user.getPassword().equals(password)) {
                if (user.isBanned()) {
                    throw new RuntimeException("သင်ဟာ Admin ရဲ့ Ban ခြင်းကို ခံထားရပါတယ်");
                }
                return user; // Login အောင်မြင်ရင် User object တစ်ခုလုံး ပြန်ပို့ပေးမယ်
            }
        }
        throw new RuntimeException("Email သို့မဟုတ် Password မှားယွင်းနေပါတယ်");
    }

    public User findById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public long countAllUsers() {
        return userRepository.count();
    }

    public void toggleUserBan(Integer id, boolean status) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setBanned(status); 
        userRepository.save(user);
    }
}