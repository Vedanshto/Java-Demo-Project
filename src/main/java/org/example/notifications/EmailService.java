package org.example.notifications;

public class EmailService implements Services{
    @Override
    public void SendMessage() {
        System.out.println("Email Notification Sent ");
    }

}
