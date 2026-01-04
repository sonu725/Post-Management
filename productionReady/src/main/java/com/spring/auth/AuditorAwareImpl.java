package com.spring.auth;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {

        // get Secrity Context
        // get authentication
        // get Principle
        // get the username
        return Optional.of("Sonu Kumar");
    }
}
