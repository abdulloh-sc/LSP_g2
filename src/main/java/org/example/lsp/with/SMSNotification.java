package org.example.lsp.with;

public class SMSNotification implements Notification{
    @Override
    public void send(String message) {
        System.out.println("sms yuborildi " + message);
    }
}
