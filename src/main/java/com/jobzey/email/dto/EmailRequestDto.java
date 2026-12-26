package com.jobzey.email.dto;
import com.jobzey.email.enums.EmailTypeEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmailRequestDto(
        @NotBlank(message = "Recipient email is required")
        @Email(message = "Invalid recipient email address")
        String recipient,

        @NotNull(message = "Email type is required")
        EmailTypeEnum emailType,

        @NotBlank(message = "Action link is required")
        String actionLink

) {
}
