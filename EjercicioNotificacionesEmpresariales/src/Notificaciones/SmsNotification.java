package Notificaciones;

public record SmsNotification(String phone, String message)
        implements Notification {
    public SmsNotification {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("El número telefónico es inválido.");
        }
    }
}
