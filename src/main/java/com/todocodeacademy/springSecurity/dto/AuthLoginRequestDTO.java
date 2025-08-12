package com.todocodeacademy.springSecurity.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;


public record AuthLoginRequestDTO(@NotBlank String username, @NotBlank String password) {
}
