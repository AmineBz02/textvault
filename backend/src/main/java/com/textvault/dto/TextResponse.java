package com.textvault.dto;

import java.time.LocalDateTime;

public record TextResponse(
    Long id,
    String content,
    LocalDateTime createdAt
) {}