package com.devtrio.tasks.domain.entity.dto;

public record ErrorResponse(
        int status,
        String message,
        String derails
) {
}
