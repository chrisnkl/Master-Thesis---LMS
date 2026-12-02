package com.chrisnkl.lmscourseservice.infrastructure.config;

import com.chrisnkl.lmscourseservice.application.port.out.CourseRepositoryPort;
import com.chrisnkl.lmscourseservice.application.service.CourseService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

@Configuration
@EnableJpaAuditing
public class ProjectConfig {

    @Bean
    public CourseService getCourseService(CourseRepositoryPort courseRepositoryPort) {
        return new CourseService(courseRepositoryPort);
    }

    /** AuditorAware bean required for @CreatedBy and @LastModifiedBy annotations to work.
     * Provides the current authenticated user for auditing purposes.
     * @return AuditorAware<String> implementation that retrieves the current authenticated user.
     */
    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication())
                .filter(Authentication::isAuthenticated)
                .map(Authentication::getName);
    }

}
