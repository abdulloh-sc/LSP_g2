package org.example.lsp.with;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        EmailNotification email = new EmailNotification();
        SMSNotification sms = new SMSNotification();
        PushNotification push = new PushNotification();
        InAppNotification inApp = new InAppNotification();

        NotificationService service = new NotificationService();


        List<Notification> notifications = List.of(email, sms, push, inApp);
        service.sendAll(notifications,"sizning buyurtmangiz tasdiqlandi");

        System.out.println("-------------------------------------------------------");

        List<Deletable> deletables = List.of(email, push, inApp);
        service.deleteAll(deletables);
    }
}
