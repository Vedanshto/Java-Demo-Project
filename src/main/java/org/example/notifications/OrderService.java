package org.example.notifications;

public class OrderService {

    Services S ;



    public void PlaceOrder( Services K )
    {
        this.S = K;
        System.out.println("Order Place");
        S.SendMessage();
    }


}
