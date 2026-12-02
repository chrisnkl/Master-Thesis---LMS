package com.chrisnkl.lmscourseservice.domain.model.course;

public record JoinRequest(

        String id,
        String userId,
        String courseCode,
        String message
) {

    public JoinRequest {
        if (userId == null || userId.isBlank()) throw new IllegalArgumentException("Invalid 'userId' parameter.");
        if (courseCode == null || courseCode.isBlank()) throw new IllegalArgumentException("Invalid 'courseCode' parameter.");
    }

    public static JoinRequest create(String userId, String courseCode) {
        return new JoinRequest(
                null,
                userId,
                courseCode,
                null
        );
    }
    public static JoinRequest create(String userId, String courseCode, String message) {
        return new JoinRequest(
                null,
                userId,
                courseCode,
                message
        );
    }

}
