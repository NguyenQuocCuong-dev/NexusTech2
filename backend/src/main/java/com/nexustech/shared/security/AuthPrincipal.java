package com.nexustech.shared.security;

public record AuthPrincipal(Long userId, String subject, String role) {
}
