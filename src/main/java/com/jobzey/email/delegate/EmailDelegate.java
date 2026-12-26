package com.jobzey.email.delegate;
import com.jobzey.email.dto.EmailRequestDto;
import com.jobzey.email.dto.EmailResponseDto;

public interface EmailDelegate {
    EmailResponseDto sendEmail(EmailRequestDto emailRequestDto);

}
