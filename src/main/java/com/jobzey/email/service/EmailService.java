package com.jobzey.email.service;

import com.jobzey.email.dto.EmailRequestDto;

public interface EmailService {
    void sendEmail(EmailRequestDto emailRequestDto);
}

