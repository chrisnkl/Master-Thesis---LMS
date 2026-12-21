package com.chrisnkl.lmscourseservice.infrastructure.web.mapper;

import com.chrisnkl.lmscourseservice.application.port.in.CreateCourseUseCase;
import com.chrisnkl.lmscourseservice.domain.model.course.Course;
import com.chrisnkl.lmscourseservice.domain.PageResult;
import com.chrisnkl.lmscourseservice.infrastructure.web.request.CreateCourseRequest;
import com.chrisnkl.lmscourseservice.infrastructure.web.response.CourseResponse;
import org.springframework.stereotype.Component;

import java.security.Principal;

@Component
public class CourseWebMapper {

    public CreateCourseUseCase.CreateCourseCommand toCommand(CreateCourseRequest request, Principal principal) {
        return new CreateCourseUseCase.CreateCourseCommand(
                request.code(),
                request.title(),
                request.summary(),
                principal.getName()
        );
    }


    public PageResult<CourseResponse> toResponsePage(PageResult<Course> pageResult) {
        return new PageResult<>(
                pageResult.items().stream().map(this::toResponse).toList(),
                pageResult.page(),
                pageResult.size(),
                pageResult.totalElements(),
                pageResult.totalPages()
        );
    }

    public CourseResponse toResponse(Course course) {
        return new CourseResponse(
                course.id(),
                course.code(),
                course.title(),
                course.summary(),
                course.ownedBy()
        );
    }
}
