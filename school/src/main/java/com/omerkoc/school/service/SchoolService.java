package com.omerkoc.school.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.omerkoc.school.client.StudentClient;
import com.omerkoc.school.dto.FullSchoolResponse;
import com.omerkoc.school.entity.School;
import com.omerkoc.school.repository.SchoolRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SchoolService {

    private final SchoolRepository schoolRepository;
    private final StudentClient studentClient;

    public void saveSchool(School school) {
        schoolRepository.save(school);
    }

    public List<School> getAllSchools() {
        return schoolRepository.findAll();
    }

    public FullSchoolResponse getSchoolWithStudents(Integer schoolId) {

        var school = schoolRepository.findById(schoolId).orElse(School.builder()
                .name("NOT FOUND")
                .email("NOT FOUND").build());

        var students = studentClient.getStudentsBySchoolId(schoolId);

        return FullSchoolResponse.builder()
                .name(school.getName())
                .email(school.getEmail())
                .students(students)
                .build();
    }
}
