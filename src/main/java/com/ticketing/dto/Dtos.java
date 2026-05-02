package com.ticketing.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

// ── Auth DTOs ─────────────────────────────────────────────

@Data
class RegisterRequest {
    @NotBlank public String name;
    @Email @NotBlank public String email;
    @NotBlank public String password;
    // role defaults to USER; set to ADMIN for admin accounts
    public String role = "USER";
}

@Data
class LoginRequest {
    @Email @NotBlank public String email;
    @NotBlank public String password;
}

@Data
class AuthResponse {
    public String token;
    public String role;
    public String userId;
    public String name;

    public AuthResponse(String token, String role, String userId, String name) {
        this.token  = token;
        this.role   = role;
        this.userId = userId;
        this.name   = name;
    }
}

// ── Ticket DTOs ───────────────────────────────────────────

@Data
class CreateTicketRequest {
    @NotBlank public String title;
    @NotBlank public String description;
}
