package com.jobzey.email.service;
import com.jobzey.email.dto.EmailRequestDto;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    private final EmailSender emailSender;
    public EmailServiceImpl(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    @Override
    public void sendEmail(EmailRequestDto emailRequestDto) {
        String subject;
        String body;

        switch (emailRequestDto.emailType()) {
            case EMAIL_VERIFICATION -> {
                subject = "Verify Your Jobzey Account";
                body = "Please verify your Jobzey account using the following link:\n\n"
                        + emailRequestDto.actionLink();
            }
            case PASSWORD_RESET -> {
                subject = "Reset Your Jobzey Password";
                body = "Reset your Jobzey password using the following link:\n\n"
                        + emailRequestDto.actionLink();
            }
            case ACCOUNT_REACTIVATION -> {
                subject = "Reactivate Your Jobzey Account";
                body = "Reactivate your Jobzey account using the following link:\n\n"
                        + emailRequestDto.actionLink();
            }
            default -> throw new IllegalArgumentException("Unsupported email type");
        }
        emailSender.sendEmail(emailRequestDto.recipient(),subject,body);
    }
}