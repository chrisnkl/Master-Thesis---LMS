package com.chrisnkl.lmscourseservice.domain.assignment;

import java.time.Instant;
import java.util.Set;

public record Assignment(

    String id,
    String title,
    String description,
    Instant dueAt,
    Set<String>
    Set<Submission> submissions,
    Instant createdAt,
    String createdBy,
    Instant updatedAt,
    String updatedBy


) {
}
