package com.example.spagts_be.dto.classes;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class UpdateClassMembersRequest {

    @NotNull
    private List<Long> userIds;
}