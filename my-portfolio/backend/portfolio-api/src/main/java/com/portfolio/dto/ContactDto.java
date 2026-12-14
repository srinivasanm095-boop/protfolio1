package com.portfolio.dto;

import jakarta.validation.constraints.*;

public record ContactDto(Long id,
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Email @Size(max = 150) String email,
        @NotBlank @Size(max = 150) String subject,
        @NotBlank @Size(max = 3000) String message,
        java.time.LocalDateTime createdAt) {}
