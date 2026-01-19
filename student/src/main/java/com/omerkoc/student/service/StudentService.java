package com.omerkoc.student.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.omerkoc.student.entity.Student;
import com.omerkoc.student.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Student> getStudentsBySchoolId(Integer schoolId) {
        return studentRepository.findBySchoolId(schoolId);
    }
}
