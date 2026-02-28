package com.isaactreinos.api.controller;

import com.isaactreinos.api.dto.ClassDTO;
import com.isaactreinos.api.dto.CreateClassRequest;
import com.isaactreinos.api.service.ClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/classes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class ClassController {

    private final ClassService classService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClassDTO> createClass(@RequestBody CreateClassRequest request) {
        var classEntity = classService.createClass(request);
        return ResponseEntity.ok(classService.convertToDTO(classEntity));
    }

    @GetMapping
    public ResponseEntity<List<ClassDTO>> getAllClasses() {
        List<ClassDTO> classes = classService.getAllClasses()
                .stream()
                .map(classService::convertToDTO)
                .toList();
        return ResponseEntity.ok(classes);
    }

    @GetMapping("/available")
    public ResponseEntity<List<ClassDTO>> getAvailableClasses() {
        List<ClassDTO> classes = classService.getAvailableClasses()
                .stream()
                .map(classService::convertToDTO)
                .toList();
        return ResponseEntity.ok(classes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassDTO> getClassById(@PathVariable Long id) {
        var classEntity = classService.getClassById(id);
        return ResponseEntity.ok(classService.convertToDTO(classEntity));
    }

    @PostMapping("/{classId}/students/{studentId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClassDTO> addStudentToClass(
            @PathVariable Long classId,
            @PathVariable Long studentId) {
        var classEntity = classService.addStudentToClass(classId, studentId);
        return ResponseEntity.ok(classService.convertToDTO(classEntity));
    }

    @DeleteMapping("/{classId}/students/{studentId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClassDTO> removeStudentFromClass(
            @PathVariable Long classId,
            @PathVariable Long studentId) {
        var classEntity = classService.removeStudentFromClass(classId, studentId);
        return ResponseEntity.ok(classService.convertToDTO(classEntity));
    }

}
