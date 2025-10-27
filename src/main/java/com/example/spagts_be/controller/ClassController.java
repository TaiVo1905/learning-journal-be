package com.example.spagts_be.controller;

import com.example.spagts_be.dto.classes.ClassRequest;
import com.example.spagts_be.dto.classes.ClassResponse;
import com.example.spagts_be.service.ClassService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
@RequiredArgsConstructor
public class ClassController {
    private final ClassService classService;

    @GetMapping()
    public ResponseEntity<List<ClassResponse>> getClasses() {
        return ResponseEntity.ok(classService.getAll());
    }

    @PostMapping()
    public ResponseEntity<ClassResponse> createClass(@RequestBody ClassRequest req) {
        return ResponseEntity.ok(classService.create(req));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ClassResponse> updateClass(@RequestBody @Valid ClassRequest req, @RequestParam Long id) {
        return ResponseEntity.ok(classService.update(req, id));
    }
}
