package com.isaactreinos.api.service;

import com.isaactreinos.api.dto.ClassDTO;
import com.isaactreinos.api.dto.CreateClassRequest;
import com.isaactreinos.api.model.Class;
import com.isaactreinos.api.model.User;
import com.isaactreinos.api.repository.ClassRepository;
import com.isaactreinos.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClassService {

    private final ClassRepository classRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    public Class createClass(CreateClassRequest request) {
        Class newClass = Class.builder()
                .name(request.getName())
                .description(request.getDescription())
                .maxStudents(request.getMaxStudents() != null ? request.getMaxStudents() : 8)
                .active(true)
                .build();
        return classRepository.save(newClass);
    }

    public Class getClassById(Long classId) {
        return classRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class not found"));
    }

    public List<Class> getAllClasses() {
        return classRepository.findByActiveTrue();
    }

    public List<Class> getAvailableClasses() {
        return classRepository.findAvailableClasses();
    }

    public Class addStudentToClass(Long classId, Long studentId) {
        Class classEntity = getClassById(classId);
        if (classEntity.isFull()) {
            throw new RuntimeException("Class is full");
        }

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        classEntity.getStudents().add(student);
        return classRepository.save(classEntity);
    }

    public Class removeStudentFromClass(Long classId, Long studentId) {
        Class classEntity = getClassById(classId);
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        classEntity.getStudents().remove(student);
        return classRepository.save(classEntity);
    }

    public ClassDTO convertToDTO(Class classEntity) {
        Set<String> studentIds = classEntity.getStudents().stream()
                .map(user -> user.getId().toString())
                .collect(Collectors.toSet());

        return ClassDTO.builder()
                .id(classEntity.getId())
                .name(classEntity.getName())
                .description(classEntity.getDescription())
                .maxStudents(classEntity.getMaxStudents())
                .currentStudents(classEntity.getStudents().size())
                .active(classEntity.getActive())
                .createdAt(classEntity.getCreatedAt())
                .build();
    }

}
