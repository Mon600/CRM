package app.infrastructure.notification.adapter;

import app.domain.port.notification.EmailSender;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Properties;

@Service
public class EmailSenderAdapter implements EmailSender {
    private final String username;
    private final Session session;

    public EmailSenderAdapter(@Value("${EMAIL_USERNAME}") String username,
                              @Value("${SMTP_HOST}") String smtpHost,
                              @Value("${SMTP_PORT}") String smtpPort,
                              @Value("${SMTP_PASSWORD}") String smtpAuth) {
        this.username = username;
        Properties properties = new Properties();
        this.session = Session.getDefaultInstance(properties, new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, smtpAuth);
                    }
                });
        properties.put("mail.smtp.host", smtpHost);
        properties.put("mail.smtp.port", smtpPort);
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.starttls.required", "true");
        properties.put("mail.smtp.connectiontimeout", "5000");
        properties.put("mail.smtp.timeout", "5000");
        properties.put("mail.smtp.writetimeout", "5000");
    }

    @Override
    @Async
    public void sendEmail(String email, String subject, String body) {
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
            message.setSubject(subject);
            message.setText(body);
            Transport.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException("Ошибка отправки письма", e);
        }
    }
}