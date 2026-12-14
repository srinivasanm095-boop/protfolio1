package com.portfolio.dto;

import jakarta.validation.constraints.*;

public record SkillDto(Long id, @NotBlank @Size(max = 60) String name, @NotBlank @Size(max = 60) String category) {}
