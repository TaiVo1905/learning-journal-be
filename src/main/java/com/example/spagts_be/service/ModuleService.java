package com.example.spagts_be.service;

import com.example.spagts_be.dto.module.ModuleResponse;
import com.example.spagts_be.dto.module.ModuleRequest;
import com.example.spagts_be.entity.Module;
import com.example.spagts_be.entity.User;
import com.example.spagts_be.exception.BaseException;
import com.example.spagts_be.exception.ErrorCodeNum;
import com.example.spagts_be.repository.ModuleRepository;
import com.example.spagts_be.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ModuleService {
    private final ModuleRepository moduleRepository;
    private final UserRepository userRepository;

    public List<ModuleResponse> getAll() {
        List<Module> modules = moduleRepository.findAll();
        return modules.stream().map(module -> {
            return new ModuleResponse(module.getId(), module.getName(), module.getTeacher());
        }).collect(Collectors.toList());
    }

    public ModuleResponse create(ModuleRequest req) {
        Module module = new Module();
        module.setName(req.getName());
        User teacher = userRepository.findById(req.getTeacherId())
                .orElseThrow(() -> new BaseException(ErrorCodeNum.TEACHER_NOT_FOUND, HttpStatus.NOT_FOUND));
        module.setTeacher(teacher);
        moduleRepository.save(module);
        return new ModuleResponse(module.getId(), module.getName(), module.getTeacher());
    }

    public ModuleResponse update(ModuleRequest req, Long id) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new BaseException(ErrorCodeNum.MODULE_NOT_FOUND, HttpStatus.NOT_FOUND));

        User teacher = userRepository.findById(req.getTeacherId())
                .orElseThrow(() -> new BaseException(ErrorCodeNum.TEACHER_NOT_FOUND, HttpStatus.NOT_FOUND));

        if(req.getTeacherId() != null) module.setTeacher(teacher);
        if(req.getName() != null) module.setName(req.getName());

        moduleRepository.save(module);

        return new ModuleResponse(module.getId(), module.getName(), module.getTeacher());
    }
}
