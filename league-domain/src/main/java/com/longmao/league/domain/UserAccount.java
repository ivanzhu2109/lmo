package com.longmao.league.domain;

import java.time.Instant;
import java.util.Set;

public record UserAccount(
        String id,
        String username,
        String passwordHash,
        String passwordSalt,
        Set<Role> roles,
        Instant createdAt,
        Instant updatedAt
) {
    public UserAccount withPassword(String hash, String salt, Instant now) {
        return new UserAccount(id, username, hash, salt, roles, createdAt, now);
    }
}
