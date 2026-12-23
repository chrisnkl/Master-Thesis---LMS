package com.chrisnkl.lmscourseservice.infrastructure.config;

import com.chrisnkl.lmscourseservice.application.port.out.CourseRepositoryPort;
import com.chrisnkl.lmscourseservice.application.service.CourseService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Configuration
@EnableJpaAuditing
public class ProjectConfig {

    @Bean
    public CourseService getCourseService(CourseRepositoryPort courseRepositoryPort) {
        return new CourseService(courseRepositoryPort);
    }

}
