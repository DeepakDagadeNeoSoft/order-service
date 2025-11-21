package com.neosoft.order_service.model;

import java.util.List;

public record LoginResponse(
        Long userId,
        String email,
        List<String> roles,
        List<String> scopes
) {}