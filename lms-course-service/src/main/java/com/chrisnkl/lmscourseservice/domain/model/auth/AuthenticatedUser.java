package com.chrisnkl.lmscourseservice.domain.model.auth;

import java.util.Set;

public record AuthenticatedUser(

        String id,
        String email,
        String name,
        Set<String> roles

) {

    public AuthenticatedUser {
        if (!isValid(id)) throw new IllegalArgumentException("Invalid 'id' parameter.");
        if (!isValid(email)) throw new IllegalArgumentException("Invalid 'email' parameter.");
    }

    private boolean isValid(String input) {
        return input != null && !input.isBlank();
    }

    public boolean hasRole(String role) {
        return roles != null && roles.contains(role);
    }

}
