package org.example.lsp.with;

public class EmailNotification implements Notification, Deletable{
    @Override
    public void delete() {
        System.out.println("email o'chirildi");
    }

    @Override
    public void send(String message) {
        System.out.println("email yuborildi " + message);
    }
}
