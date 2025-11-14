package com.marketplace.marketrestapi.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record ProductRequest(
    @NotBlank String name,
    @Size(max = 100) String description,
    BigDecimal price,
    Long ownerId) {}
