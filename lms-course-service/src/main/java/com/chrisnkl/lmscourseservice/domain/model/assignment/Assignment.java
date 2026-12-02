package com.chrisnkl.lmscourseservice.domain.model.assignment;

import com.chrisnkl.lmscourseservice.domain.model.file_submission.Submission;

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
