package Notificaciones;

public record PushNotification(String token, String message)
        implements Notification {
    public PushNotification {
        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("El Token es inválido.");
        }

    }

}
