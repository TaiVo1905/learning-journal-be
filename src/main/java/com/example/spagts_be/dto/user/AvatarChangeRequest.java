package com.example.spagts_be.dto.user;

import com.example.spagts_be.validation.ValidImageType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class AvatarChangeRequest {
    @NotNull(message = "Password can't be null.")
    @ValidImageType
    private MultipartFile file;
}
