package com.jobzey.email.controller;
import com.jobzey.email.delegate.EmailDelegate;
import com.jobzey.email.dto.EmailRequestDto;
import com.jobzey.email.dto.EmailResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/email")
public class EmailController {
    private final EmailDelegate emailDelegate;
    public EmailController(EmailDelegate emailDelegate) {
        this.emailDelegate = emailDelegate;
    }

    @PostMapping("/send")
    public ResponseEntity<EmailResponseDto> sendEmail(@Valid @RequestBody EmailRequestDto emailRequestDto) {
        EmailResponseDto response = emailDelegate.sendEmail(emailRequestDto);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @GetMapping("/check")
    public String healthCheck(){
        return "I am Healthy";
    }
}