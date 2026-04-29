package org.example.lsp.with;

public class InAppNotification implements Notification, Deletable{
    @Override
    public void delete() {
        System.out.println("inApp ochirildi");
    }

    @Override
    public void send(String message) {
        System.out.println("inapp xabar yuborildi " + message);
    }
}
