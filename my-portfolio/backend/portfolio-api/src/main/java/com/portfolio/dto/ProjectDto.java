package com.portfolio.dto;

import jakarta.validation.constraints.*;

public record ProjectDto(Long id,
        @NotBlank @Size(max = 120) String title,
        @NotBlank @Size(max = 2000) String description,
        @NotBlank @Size(max = 255) String technologies,
        @Size(max = 500) @Pattern(regexp = "^$|^(https?://|/).*") String imageUrl,
        @Size(max = 500) @Pattern(regexp = "^$|^https?://.*") String githubUrl,
        @Size(max = 500) @Pattern(regexp = "^$|^https?://.*") String liveUrl) {}
