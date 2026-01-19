package com.omerkoc.school.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.omerkoc.school.entity.Student;

@FeignClient(name = "student", url = "${application.config.students-url}")
public interface StudentClient {

    @GetMapping("/getAllBySchoolId/{schoolId}")
    List<Student> getStudentsBySchoolId(@PathVariable Integer schoolId);
}
