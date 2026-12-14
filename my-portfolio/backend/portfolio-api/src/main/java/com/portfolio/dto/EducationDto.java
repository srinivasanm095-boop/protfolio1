package com.portfolio.dto;

import jakarta.validation.constraints.*;

public record EducationDto(Long id,
        @NotBlank @Pattern(regexp = "EDUCATION|EXPERIENCE") String type,
        @NotBlank @Size(max = 150) String title,
        @NotBlank @Size(max = 200) String institution,
        @Size(max = 40) String period,
        @Size(max = 60) String score) {}
