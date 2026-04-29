package org.example.lsp.with;

import java.util.List;

public class NotificationService {

    public void sendAll(List<Notification> notifications, String message){
        for (Notification notification : notifications){
            notification.send(message);
        }
    }

    public void deleteAll(List<Deletable> deletables){
        for (Deletable deletable : deletables){
            deletable.delete();
        }

    }

}
