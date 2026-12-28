package io.github.yizhao19.starter;

import io.github.yizhao19.starter.auth.JwtService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class JwtServiceTest {

    private final JwtService jwtService = new JwtService("test-secret-at-least-32-characters-long", 1);

    @Test
    void issuedTokenCanBeVerified() {
        assertEquals("admin", jwtService.verify(jwtService.issue("admin")));
    }

    @Test
    void tamperedTokenIsRejected() {
        String token = jwtService.issue("admin");
        assertNull(jwtService.verify(token + "x"));
    }
}
