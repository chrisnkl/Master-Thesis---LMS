package com.chrisnkl.lmscourseservice.infrastructure.persistence;

import com.chrisnkl.lmscourseservice.application.port.out.CourseRepositoryPort;
import com.chrisnkl.lmscourseservice.domain.model.course.Course;
import com.chrisnkl.lmscourseservice.domain.PageResult;
import com.chrisnkl.lmscourseservice.infrastructure.persistence.repository.JpaCourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CourseRepositoryAdapter implements CourseRepositoryPort {

    private final JpaCourseRepository courseRepository;

    @Override
    public Course createCourse(String code, String title, String summary, String ownedBy) {
        return null;
    }

    @Override
    public PageResult<Course> getCourses(String userId, int page, int size) {
        return null;
    }

    @Override
    public PageResult<Course> getParticipatedCourses(String userId, int page, int size) {
        return null;
    }

    @Override
    public boolean existsByCode(String code) {
        return false;
    }

    @Override
    public Course save(Course course) {
        return null;
    }
}
