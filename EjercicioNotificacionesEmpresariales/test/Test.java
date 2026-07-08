
import java.util.Scanner;
import Notificaciones.EmailNotification;
import Notificaciones.Notification;
import Notificaciones.PushNotification;
import Notificaciones.SmsNotification;

public class Test {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("¿Cuántas notificaciones desea registrar?: ");
        int cantidad = entrada.nextInt();
        entrada.nextLine();
        Notification[] notifications = new Notification[cantidad];

        for (int i = 0; i < notifications.length; i++) {
            System.out.println();
            System.out.println("===== NOTIFICACIÓN " + (i + 1) + " =====");
            System.out.println("1. Email");
            System.out.println("2. SMS");
            System.out.println("3. Push");
            System.out.print("Seleccione una opción: ");
            int opcion = entrada.nextInt();
            entrada.nextLine();
            try {
                switch (opcion) {
                    case 1 -> {

                        System.out.print("Correo: ");
                        String email = entrada.nextLine();
                        System.out.print("Asunto: ");
                        String subject = entrada.nextLine();
                        System.out.print("Mensaje: ");
                        String message = entrada.nextLine();
                        notifications[i] = new EmailNotification(email, subject, message);
                    }
                    case 2 -> {

                        System.out.print("Número telefónico: ");
                        String phone = entrada.nextLine();
                        System.out.print("Mensaje: ");
                        String message = entrada.nextLine();
                        notifications[i] = new SmsNotification(phone, message);
                    }
                    case 3 -> {

                        System.out.print("Token: ");
                        String token = entrada.nextLine();
                        System.out.print("Mensaje: ");
                        String message = entrada.nextLine();
                        notifications[i] = new PushNotification(token, message);
                    }
                    default -> {
                        System.out.println("Opción inválida.");
                        i--;
                    }
                }

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                i--;
            }
        }
        int email = 0, sms = 0, push = 0;
        for (Notification notification : notifications) {
            switch (notification) {
                case EmailNotification e -> email++;
                case SmsNotification s -> sms++;
                case PushNotification p -> push++;
            }

        }
        System.out.println();
        System.out.println("========= RESUMEN =========");
        System.out.println("Numero de correos enviados: " + email);
        System.out.println("Numero de SMS enviados: " + sms);
        System.out.println("Push enviados: " + push);
        System.out.println("Total de: " + notifications.length);
        entrada.close();
    }
}