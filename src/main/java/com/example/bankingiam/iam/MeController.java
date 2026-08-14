package com.example.bankingiam.iam;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/me")
public class MeController {

    @GetMapping
    public Map<String, Object> me(
            Authentication authentication) {

        return Map.of(
                "username",
                authentication.getName(),

                "authenticated",
                authentication.isAuthenticated(),

                "authorities",
                authentication.getAuthorities()
                        .stream()
                        .map(Object::toString)
                        .toList()
        );
    }
}