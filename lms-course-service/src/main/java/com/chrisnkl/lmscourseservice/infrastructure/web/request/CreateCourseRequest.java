package com.chrisnkl.lmscourseservice.infrastructure.web.request;

import com.chrisnkl.lmscourseservice.domain.model.course.Course;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateCourseRequest(

        @NotBlank
        @Pattern(regexp = Course.CODE_REGEX)
        String code,

        @NotBlank
        @Size(min =  5, max = 100)
        String title,

        String summary

) {
}
