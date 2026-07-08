package Notificaciones;

public sealed interface Notification
        permits EmailNotification,
        SmsNotification,
        PushNotification {
}
