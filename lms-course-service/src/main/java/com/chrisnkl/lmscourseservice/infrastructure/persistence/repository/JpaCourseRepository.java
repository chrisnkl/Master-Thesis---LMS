package com.chrisnkl.lmscourseservice.infrastructure.persistence.repository;

import com.chrisnkl.lmscourseservice.infrastructure.persistence.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaCourseRepository extends JpaRepository<CourseEntity, String> {
}
