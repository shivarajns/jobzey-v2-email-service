package com.jobzey.email.delegate;
import com.jobzey.email.dto.EmailRequestDto;
import com.jobzey.email.dto.EmailResponseDto;
import com.jobzey.email.service.EmailService;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class EmailDelegateImpl implements EmailDelegate {
    private final EmailService emailService;
    public EmailDelegateImpl(EmailService emailService) {
        this.emailService = emailService;
    }

    @Override
    public EmailResponseDto sendEmail(EmailRequestDto emailRequestDto) {
        emailService.sendEmail(emailRequestDto);
        return new EmailResponseDto(true,"Email request accepted for processing",LocalDateTime.now());
    }
}
