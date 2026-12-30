package com.jobzey.email.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.Map;

@Component
public class EmailSender {
    private static final Logger logger = LoggerFactory.getLogger(EmailSender.class);
    private final RestClient restClient;
    private final String senderEmail;

    public EmailSender(@Value("${brevo.api-key}") String apiKey, @Value("${brevo.sender.email}") String senderEmail) {
        this.restClient = RestClient.builder().baseUrl("https://api.brevo.com/v3").defaultHeader("api-key", apiKey).build();
        this.senderEmail = senderEmail;
    }

    @Async("emailTaskExecutor")
    public void sendEmail(String recipient, String subject, String body) {
        try {
            Map<String, Object> request = Map.of("sender", Map.of("name", "Jobzey","email", senderEmail),
                    "to", List.of(Map.of("email", recipient)),
                    "subject", subject,
                    "textContent", body
            );

            restClient.post()
                    .uri("/smtp/email")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .toBodilessEntity();

            logger.info("Email accepted by Brevo for: {}", recipient);

        } catch (Exception exception) {
            logger.error("Failed to send email to: {}", recipient, exception);
        }
    }
}
