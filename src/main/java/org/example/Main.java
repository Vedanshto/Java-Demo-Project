package org.example;

import org.example.notifications.EmailService;
import org.example.notifications.OrderService;
import org.example.notifications.PoPNotifications;

public class Main {


   public static void main() {
       OrderService Order = new OrderService();

       EmailService email = new EmailService();
       Order.PlaceOrder(email);
        }
    }

