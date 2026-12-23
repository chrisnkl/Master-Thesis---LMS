package com.chrisnkl.lmscourseservice.infrastructure.security;

import com.chrisnkl.lmscourseservice.domain.model.auth.AuthenticatedUser;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class CurrentUserArgumentResolver implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(CurrentUser.class) && AuthenticatedUser.class.isAssignableFrom(parameter.getParameterType());
    }

    @Override
    public @Nullable Object resolveArgument(MethodParameter parameter, @Nullable ModelAndViewContainer mavContainer, NativeWebRequest webRequest, @Nullable WebDataBinderFactory binderFactory) throws Exception {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) throw new AccessDeniedException("No authenticated user found.");

        if (authentication instanceof JwtAuthenticationToken token) {
            Jwt jwt = token.getToken();

            String oid = jwt.getClaimAsString("oid");
            String email = jwt.getClaimAsString("email") != null ? jwt.getClaimAsString("email") : jwt.getClaimAsString("preferred_username");
            String name = jwt.getClaimAsString("name");

            List<String> rolesClaim = jwt.getClaimAsStringList("roles");
            Set<String> roles = rolesClaim != null ? Set.copyOf(rolesClaim) : Set.of();

            return new AuthenticatedUser(oid, email, name, roles);
        }

        Set<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(a -> a!=null && a.startsWith("ROLE_") ? a.substring(5) : a!=null ? a : "")
                .collect(Collectors.toUnmodifiableSet());

        return new AuthenticatedUser(
                authentication.getName(),
                null,
                authentication.getName(),
                roles
        );
    }
}
