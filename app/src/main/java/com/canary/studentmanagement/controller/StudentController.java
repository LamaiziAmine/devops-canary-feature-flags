package com.canary.studentmanagement.controller;

import com.canary.studentmanagement.model.Student;
import com.canary.studentmanagement.service.StudentService;
import com.canary.studentmanagement.service.VersionService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class StudentController {

    private final StudentService studentService;
    private final VersionService versionService;

    public StudentController(
            StudentService studentService,
            VersionService versionService) {

        this.studentService = studentService;
        this.versionService = versionService;
    }

    // Identifier la version
    @GetMapping("/version")
    public Map<String, String> getVersion() {

        return Map.of(
            "version", versionService.getVersion(),
            "message", versionService.isV2()
                ? "Canary application"
                : "Stable application"
        );
    }

    // Liste des étudiants
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Consulter un étudiant
    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(
            @PathVariable Long id) {

        Student student =
                studentService.getStudentById(id);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);
    }

    // Recherche classique disponible dans V1 et V2
    @GetMapping("/students/search")
    public List<Student> searchStudents(
            @RequestParam String name) {

        return studentService.searchStudents(name);
    }

    // Recherche avancée uniquement dans V2
    @GetMapping("/students/search/advanced")
    public ResponseEntity<?> advancedSearch(
            @RequestParam String name,
            @RequestParam String city) {

        if (!versionService.isV2()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                        "message",
                        "Advanced search is not available in V1"
                    ));
        }

        return ResponseEntity.ok(
            studentService.advancedSearch(name, city)
        );
    }
}