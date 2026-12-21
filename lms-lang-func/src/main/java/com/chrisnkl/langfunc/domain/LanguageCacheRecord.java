package com.chrisnkl.langfunc.domain;

import com.chrisnkl.libs.exception.impl.DomainException;
import java.time.Instant;
import java.util.Map;

public record LanguageCacheRecord(
        Map<String, String> translations,
        Instant expiresAt
) {
    public LanguageCacheRecord {
        if (translations == null) throw new DomainException("Translations cannot be null.");
        if (expiresAt == null) throw new DomainException("expiresAt cannot be null.");
        translations = Map.copyOf(translations);
    }

    public static LanguageCacheRecord withTtlSeconds(Map<String, String> translations, long ttlSeconds) {
        if (ttlSeconds <= 0) throw new DomainException("TTL must be positive.");
        return new LanguageCacheRecord(translations, Instant.now().plusSeconds(ttlSeconds));
    }

    public boolean isActive() {
        return Instant.now().isBefore(expiresAt);
    }
}