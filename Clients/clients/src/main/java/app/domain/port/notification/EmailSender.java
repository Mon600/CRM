package app.domain.port.notification;

public interface EmailSender {
    void sendEmail(String email, String subject, String body);
}