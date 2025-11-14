package com.marketplace.marketrestapi.controller;

import java.math.BigDecimal;

public record ProductResponse(
    Long id, String name, String description, BigDecimal price, Long ownerId) {}
