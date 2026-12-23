package com.chrisnkl.lmscourseservice.application.port.in;

import com.chrisnkl.lmscourseservice.domain.model.course.Course;
import com.chrisnkl.lmscourseservice.domain.PageResult;
import com.chrisnkl.lmscourseservice.domain.exception.course.NotFoundCourseException;

public interface GetCoursesUseCase {

    // Returns all the courses
    PageResult<Course> getCourses(String userId, int page, int size) throws NotFoundCourseException;

    // Returns the user's participated courses
    PageResult<Course> getParticipatedCourses(String userId, int page, int size) throws NotFoundCourseException;

}
