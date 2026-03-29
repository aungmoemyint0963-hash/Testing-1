package com.springboot.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageService {
    // Base directory ကိုပဲ သတ်မှတ်ထားပြီး sub-folder တွေကို Dynamic သုံးပါမယ်
    private final String baseUploadDir = "src/main/resources/static/uploads/";

    public String storeFile(MultipartFile file, String subFolder) throws IOException {
        // subFolder parameter ထည့်လိုက်ခြင်းဖြင့် profiles, channels, videos စသဖြင့် ခွဲသိမ်းလို့ရသွားပါပြီ
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        
        // folder path ကို တည်ဆောက်ခြင်း
        Path uploadPath = Paths.get(baseUploadDir + subFolder + "/");
        
        // folder မရှိသေးရင် အလိုအလျောက် ဆောက်ပေးမယ်
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path targetLocation = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
        
        return fileName;
    }
}