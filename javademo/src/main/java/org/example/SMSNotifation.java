package org.example;

public class SMSNotifation implements NotificationService{
    @Override
    public void sendNotification(){
        System.out.println("sms send");
    }
}
