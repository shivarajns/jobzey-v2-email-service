package com.jobzey.email.dto;
import java.time.LocalDateTime;

public record EmailResponseDto(
        boolean success,
        String message,
        LocalDateTime timestamp
) {
}
