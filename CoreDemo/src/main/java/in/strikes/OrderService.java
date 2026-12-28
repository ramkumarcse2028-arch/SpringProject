package in.strikes;

import in.strikes.notification.NotificationService;

import javax.management.Notification;

public class OrderService {
    NotificationService notification;
    public OrderService(NotificationService notification){
        this.notification = notification;
    }
    public OrderService(){

    }
    public void placeOrder(){
        System.out.println("Order place");
        notification.sendNotification();
    }
    public void setNotification(NotificationService notification) {
        this.notification = notification;
    }
}
