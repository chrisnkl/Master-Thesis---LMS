package com.chrisnkl.lmscourseservice.infrastructure.web.controller;

import com.chrisnkl.lmscourseservice.application.port.in.CreateCourseUseCase;
import com.chrisnkl.lmscourseservice.application.port.in.GetCoursesUseCase;
import com.chrisnkl.lmscourseservice.domain.model.auth.AuthenticatedUser;
import com.chrisnkl.lmscourseservice.domain.model.course.Course;
import com.chrisnkl.lmscourseservice.domain.PageResult;
import com.chrisnkl.lmscourseservice.infrastructure.security.CurrentUser;
import com.chrisnkl.lmscourseservice.infrastructure.web.mapper.CourseWebMapper;
import com.chrisnkl.lmscourseservice.infrastructure.web.request.CreateCourseRequest;
import com.chrisnkl.lmscourseservice.infrastructure.web.response.ApiResponse;
import com.chrisnkl.lmscourseservice.infrastructure.web.response.CourseResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping(value =  {"/api/secure/course"})
@PreAuthorize("isAuthenticated()")
@RequiredArgsConstructor
// TODO: add OpenAPI spec
public class CourseController {

    private final CourseWebMapper courseWebMapper;

    private final GetCoursesUseCase getCoursesUseCase;
    private final CreateCourseUseCase createCourseUseCase;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<?>> getParticipatedCourses(
            @CurrentUser AuthenticatedUser authenticatedUser,
            @Validated @RequestParam(required = false, defaultValue =  "0") @Min(0) int page,
            @Validated @RequestParam(required = false, defaultValue = "20") @Min(1) @Max(100) int size) {

        PageResult<Course> coursePageResult = getCoursesUseCase.getParticipatedCourses(authenticatedUser.id(), page, size);
        PageResult<CourseResponse> responsePageResult = courseWebMapper.toResponsePage(coursePageResult);

        return ResponseEntity.ok(ApiResponse.ok("Participated courses retrieved successfully.", responsePageResult));
    }

    @GetMapping("/owned")
    @PreAuthorize("hasAnyRole('PROFESSOR', 'ADMIN')")
    public ResponseEntity<ApiResponse<?>> getOwnedCourses(
            @CurrentUser AuthenticatedUser authenticatedUser,
            @Validated @RequestParam(required = false, defaultValue =  "0") @Min(0) int page,
            @Validated @RequestParam(required = false, defaultValue = "20") @Min(1) @Max(100) int size) {

        PageResult<Course> coursePageResult = getCoursesUseCase.getCourses(authenticatedUser.id(), page, size);
        PageResult<CourseResponse> responsePageResult = courseWebMapper.toResponsePage(coursePageResult);

        return ResponseEntity.ok(ApiResponse.ok("Owned courses retrieved successfully.", responsePageResult));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> getCourses(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "20") int size) {

        PageResult<Course> coursePageResult =  getCoursesUseCase.getCourses(userId, page, size);

        PageResult<CourseResponse> responsePageResult = courseWebMapper.toResponsePage(coursePageResult);

        return ResponseEntity.ok(ApiResponse.ok("Courses retrieved successfully.", responsePageResult));

    }

    @PostMapping
    @PreAuthorize("hasAnyRole('PROFESSOR', 'ADMIN')") // verify that professor should be able to create a course based on ui
    public ResponseEntity<ApiResponse<CourseResponse>> createCourse(@Valid @RequestBody CreateCourseRequest request, Principal principal) {

        Course course = createCourseUseCase.create(courseWebMapper.toCommand(request, principal));
        CourseResponse response = null;

        return ResponseEntity.status(201).body(ApiResponse.created("Course has been created successfully.", response));
    }

}
