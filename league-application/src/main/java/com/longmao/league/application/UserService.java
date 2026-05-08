package com.longmao.league.application;

import com.longmao.league.domain.Role;
import com.longmao.league.domain.UserAccount;
import com.longmao.league.domain.ValidationRules;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.EnumSet;
import java.util.Set;
import java.util.UUID;

@Service
public class UserService {
    private final InMemoryLeagueStore store;

    public UserService(InMemoryLeagueStore store) {
        this.store = store;
    }

    public UserAccount register(String username, String password, Set<Role> roles) {
        ValidationRules.requireMinimumPassword(password);
        String salt = randomSalt();
        String hash = hash(password, salt);
        UserAccount account = new UserAccount(UUID.randomUUID().toString(), username, hash, salt, roles.isEmpty() ? EnumSet.of(Role.REVIEWER) : EnumSet.copyOf(roles), Instant.now(), Instant.now());
        store.users.put(username, account);
        return account;
    }

    public boolean authenticate(String username, String password) {
        UserAccount account = store.users.get(username);
        return account != null && account.passwordHash().equals(hash(password, account.passwordSalt()));
    }

    private String randomSalt() {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    private String hash(String password, String salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] output = digest.digest((salt + ":" + password).getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(output);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("sha-256 not available", e);
        }
    }
}
