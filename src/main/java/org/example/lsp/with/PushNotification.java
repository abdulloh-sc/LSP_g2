package org.example.lsp.with;

public class PushNotification implements Notification, Deletable{

    private long sendTime;
    @Override
    public void delete() {
        long passedSeconds = (System.currentTimeMillis() - sendTime) / 1000;

        if (passedSeconds <= 500){
            System.out.println("push xabar ochirildi");
        } else {
            System.out.println("5 daqiqadan ochib ketdi");
        }
    }

    @Override
    public void send(String message) {
        this.sendTime = System.currentTimeMillis();
        System.out.println("push habar yuborildi " + message);
    }
}
