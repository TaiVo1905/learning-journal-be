package com.example.spagts_be.controller;

import com.example.spagts_be.dto.module.ModuleRequest;
import com.example.spagts_be.dto.module.ModuleResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modules")
@RequiredArgsConstructor
public class ModuleController {
    private final ModuleService moduleService;

    @GetMapping()
    public ResponseEntity<List<ModuleResponse>> getModules() {
        return ResponseEntity.ok(moduleService.getAll());
    }

    @PostMapping()
    public ResponseEntity<ModuleResponse> createModule(@RequestBody ModuleRequest req) {
        return ResponseEntity.ok(moduleService.create(req));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ModuleResponse> updateModule(@RequestBody @Valid ModuleRequest req, @RequestParam Long id) {
        return ResponseEntity.ok(moduleService.update(req, id));
    }
}
