package com.example.spagts_be.service;

import com.cloudinary.Cloudinary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryService {
    private final Cloudinary cloudinary;

    public String upload(MultipartFile file, String folder) {
        try {
            Map<String, Object> options = Map.of(
                    "folder", folder,
                    "resource_type", "auto",
                    "use_filename", false,
                    "unique_filename", true,
                    "overwrite", false
            );
            return cloudinary.uploader().upload(file.getBytes(), options).get("public_id").toString();
        } catch (IOException e) {
            throw new RuntimeException("Upload failed", e);
        }
    }

    public Map<?, ?> deleteByPublicId(String publicId) {
        try {
            return cloudinary.uploader().destroy(publicId, Map.of("resource_type", "image"));
        } catch (IOException e) {
            throw new RuntimeException("Delete failed", e);
        }
    }

    public String getImageUrl (String publicId) {
        return cloudinary.url().secure(true).generate(publicId);
    }
}

