package com.example.spagts_be.config;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {
    @Bean
    public Cloudinary cloudinary(
            @Value("${cloudinary.cloudinary-url}") String cloudinaryUrl
    ) {

        return new Cloudinary(cloudinaryUrl);
    }
}

