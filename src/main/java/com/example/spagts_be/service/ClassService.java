package com.example.spagts_be.service;

import com.example.spagts_be.dto.classes.ClassRequest;
import com.example.spagts_be.dto.classes.ClassResponse;
import com.example.spagts_be.entity.ClassEntity;
import com.example.spagts_be.entity.User;
import com.example.spagts_be.exception.BaseException;
import com.example.spagts_be.exception.ErrorCodeNum;
import com.example.spagts_be.repository.ClassRepository;
import com.example.spagts_be.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClassService {
    private final ClassRepository classRepository;
    private final UserRepository userRepository;

    public List<ClassResponse> getAll() {
        List<ClassEntity> classes = classRepository.getAll();
        return classes.stream().map(classItem -> {
            return new ClassResponse(classItem.getId(), classItem.getName(), classItem.getTeacher());
        }).collect(Collectors.toList());
    }

    public ClassResponse create(ClassRequest req) {
        ClassEntity classItem = new ClassEntity();
        classItem.setName(req.getName());
        User teacher = userRepository.findById(req.getTeacherId())
                        .orElseThrow(() -> new BaseException(ErrorCodeNum.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
        classItem.setTeacher(teacher);
        classRepository.save(classItem);
        return new ClassResponse(classItem.getId(), classItem.getName(), classItem.getTeacher());
    }

    public ClassResponse update(ClassRequest req, Long id) {
        ClassEntity classItem = classRepository.findById(id)
                .orElseThrow(() -> new BaseException(ErrorCodeNum.CLASS_NOT_FOUND, HttpStatus.NOT_FOUND));

        User teacher = userRepository.findById(req.getTeacherId())
                .orElseThrow(() -> new BaseException(ErrorCodeNum.TEACHER_NOT_FOUND, HttpStatus.NOT_FOUND));

        if(req.getTeacherId() != null) classItem.setTeacher(teacher);
        if(req.getName() != null) classItem.setName(req.getName());

        classRepository.save(classItem);

        return new ClassResponse(classItem.getId(), classItem.getName(), classItem.getTeacher());
    }
}
