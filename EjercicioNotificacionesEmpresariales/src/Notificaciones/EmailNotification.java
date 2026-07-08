package Notificaciones;

public record EmailNotification(String email, String subject, String message)
        implements Notification {
    public EmailNotification {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("El correo electrónico inválido.");
        }
    }
}
