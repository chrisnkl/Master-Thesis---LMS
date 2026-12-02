package com.chrisnkl.lmscourseservice.domain.model.course;

import com.chrisnkl.lmscourseservice.domain.model.assignment.Assignment;
import com.chrisnkl.lmscourseservice.domain.exception.validation.InputValidationException;

import java.time.Instant;
import java.util.Set;
import java.util.regex.Pattern;

public record Course(

        String id,
        String code,
        String title,
        String summary,
        String ownedBy,
        Set<String> assistants,
        Set<Assignment> assignments,
        Set<String> students,
        Set<JoinRequest> joinRequests,
        boolean locked,
        LockType lockType,
        String password,
        long version,
        Set<CourseActionLog> logs,
        Instant createdAt,
        Instant updatedAt


){

    public static final String CODE_REGEX = "^[A-Z]{5}-[0-9]{2}$";
    private static final Pattern CODE_PATTERN = Pattern.compile(CODE_REGEX);

    public Course {
        if (!isValidCode(code)) throw new InputValidationException("Invalid 'code' pattern.");
        if (title == null || title.isBlank()) throw new InputValidationException("Invalid 'title' parameter.");

        assistants = assistants != null ? Set.copyOf(assistants) : Set.of();
        assignments = assignments != null ? Set.copyOf(assignments) : Set.of();
        students = students != null ? Set.copyOf(students) : Set.of();
        joinRequests = joinRequests != null ? Set.copyOf(joinRequests) : Set.of();
        logs = logs != null ? Set.copyOf(logs) : Set.of();

    }

    public static boolean isValidCode(String code) {
        return code != null && !code.isBlank() && CODE_PATTERN.matcher(code).matches();
    }

    public static boolean isLockedAndPasswordProtected(Course course) {
        return course.locked() && course.lockType() == LockType.PASSWORD;
    }

    public static boolean isLockedAndRequestProtected(Course course) {
        return course.locked() && course.lockType() == LockType.REQUEST;
    }

    public static Course create(
            String code,
            String title,
            String summary,
            String ownedBy
    ) {

        Instant now = Instant.now();

        return new Course(
                null,
                code,
                title,
                summary,
                ownedBy,
                Set.of(),
                Set.of(),
                Set.of(),
                Set.of(),
                false,
                LockType.REQUEST,
                null,
                0L,
                Set.of(),
                now,
                now
        );

    }

    public enum LockType { PASSWORD, REQUEST }

}
