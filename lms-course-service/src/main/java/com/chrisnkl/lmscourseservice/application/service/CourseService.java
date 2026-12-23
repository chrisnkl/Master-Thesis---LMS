package com.chrisnkl.lmscourseservice.application.service;

import com.chrisnkl.lmscourseservice.application.port.in.CreateCourseUseCase;
import com.chrisnkl.lmscourseservice.application.port.in.GetCoursesUseCase;
import com.chrisnkl.lmscourseservice.application.port.out.CourseRepositoryPort;
import com.chrisnkl.lmscourseservice.domain.exception.course.NotFoundCourseException;
import com.chrisnkl.lmscourseservice.domain.model.course.Course;
import com.chrisnkl.lmscourseservice.domain.PageResult;
import com.chrisnkl.lmscourseservice.domain.exception.course.CourseCreationException;

public class CourseService implements CreateCourseUseCase, GetCoursesUseCase {

    private final CourseRepositoryPort courseRepositoryPort;

    public CourseService(CourseRepositoryPort courseRepositoryPort) {
        this.courseRepositoryPort = courseRepositoryPort;
    }

    @Override
    public Course create(CreateCourseCommand command) {

        if (courseRepositoryPort.existsByCode(command.code())) throw new CourseCreationException(String.format("Course with code %s already exists.", command.code()));
        Course course = Course.create(command.code(), command.title(), command.summary(), command.ownedBy());

        return courseRepositoryPort.save(course);

    }


    @Override
    public PageResult<Course> getCourses(String userId, int page, int size) throws NotFoundCourseException {
        return courseRepositoryPort.getCourses(userId, page, size);
    }

    @Override
    public PageResult<Course> getParticipatedCourses(String userId, int page, int size) throws NotFoundCourseException {
        return courseRepositoryPort.getParticipatedCourses(userId, page, size);
    }
}
