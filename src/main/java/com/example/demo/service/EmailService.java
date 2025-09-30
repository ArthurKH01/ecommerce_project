package com.example.demo.service;

import com.example.demo.dto.MailBody;
import com.example.demo.exception.EmailNotFoundException;
import com.example.demo.exception.EmailSendingException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class EmailService {
    final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    String fromAddress;

    public void sendSimpleMessage(MailBody mailBody) {
        if (mailBody == null) {
            throw new EmailNotFoundException("MailBody cannot be null!");
        }
        try {
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setTo(mailBody.to());
            simpleMailMessage.setFrom(fromAddress);
            simpleMailMessage.setText(mailBody.text());
            simpleMailMessage.setSubject(mailBody.subject());

            javaMailSender.send(simpleMailMessage);
        } catch (Exception e) {
            throw new EmailSendingException("Failed to send email to: " + mailBody.to());
        }
    }
}
