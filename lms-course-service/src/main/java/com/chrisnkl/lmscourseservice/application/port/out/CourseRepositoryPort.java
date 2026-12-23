package com.chrisnkl.lmscourseservice.application.port.out;

import com.chrisnkl.lmscourseservice.domain.model.course.Course;
import com.chrisnkl.lmscourseservice.domain.PageResult;

public interface CourseRepositoryPort {

    Course createCourse(String code, String title, String summary, String ownedBy);
    PageResult<Course> getCourses(String userId, int page, int size);
    PageResult<Course> getParticipatedCourses(String userId, int page, int size);
    boolean existsByCode(String code);
    Course save(Course course);

}
