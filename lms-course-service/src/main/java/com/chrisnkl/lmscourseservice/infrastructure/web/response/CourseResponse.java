package com.chrisnkl.lmscourseservice.infrastructure.web.response;

public record CourseResponse(

        String id,
        String code,
        String title,
        String summary,
        String ownedBy
){
}
