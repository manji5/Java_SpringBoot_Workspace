package com.school.management_system.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.school.management_system.entity.Student;
import com.school.management_system.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public void saveStudent(Student student) {
        Optional<Student> studentByEmail = studentRepository.findStudentByEmail(student.getEmail());

        if (studentByEmail.isPresent()) {
            throw new IllegalStateException(
                    "Hata: Bu email adresi (" + student.getEmail() + ") zaten sistemde kayıtlı");
        }

        studentRepository.save(student);
        System.out.println("Öğrenci başarıyla eklendi: " + student.getFirstName());
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
