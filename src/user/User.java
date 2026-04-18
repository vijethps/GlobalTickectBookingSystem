// File: user/User.java
package user;

import transport.*;
import hotel.*;
import payment.*;

public class User {
    private String name;

    public void setname(String name){
        this.name = name;
    }
    public String getname(){
        return name;
    }

    public void makeBooking(Transport transport, String from, String to, String type,Hotel hotel, Payment payment) {
        System.out.println("------------------------------------------------------------------------------------");
        System.out.println("Hello, " + getname());
        transport.book(from, to, type);
        hotel.book();
        payment.pay();
        System.out.println("Booking completed successfully!\n");
        System.out.println("---------------------------------------------------------------------------------------");
    }
}
