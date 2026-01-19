package com.omerkoc.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.omerkoc.school.entity.School;

@Repository
public interface SchoolRepository extends JpaRepository<School, Integer> {

}
