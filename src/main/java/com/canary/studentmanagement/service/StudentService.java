package com.canary.studentmanagement.service;

import com.canary.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = List.of(
        new Student(1L, "Amine", "amine@gmail.com", "El Kelaa des Sraghna"),
        new Student(2L, "Youssef", "youssef@gmail.com", "Rabat"),
        new Student(3L, "Sara", "sara@gmail.com", "Casablanca"),
        new Student(4L, "Omar", "omar@gmail.com", "Tangier"),
        new Student(5L, "Salma", "salma@gmail.com", "Marrakech")
    );

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    // V1 : recherche classique
    public List<Student> searchStudents(String name) {
        return students.stream()
                .filter(student ->
                    student.name().toLowerCase()
                        .contains(name.toLowerCase()))
                .toList();
    }

    // V2 : recherche avancée par nom et ville
    public List<Student> advancedSearch(String name, String city) {
        return students.stream()
                .filter(student ->
                    student.name().toLowerCase()
                        .contains(name.toLowerCase()))
                .filter(student ->
                    student.city().equalsIgnoreCase(city))
                .toList();
    }
}