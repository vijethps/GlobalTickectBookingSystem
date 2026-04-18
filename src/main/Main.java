package main;
import transport.*;
import payment.*;
import hotel.*;
import user.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter your name");
        String user_name = scan.nextLine();
        System.out.println("enter the starting location");
        String st = scan.nextLine();
        System.out.println("enter the destination");
        String des = scan.nextLine();
        System.out.println("Enter the hotel name");
        String ht = scan.nextLine();
        System.out.println("Enter the mode of Transport");
        System.out.println("Car or Train or Flight");
        String mode = scan.nextLine();
        User u = new User();
        u.setname(user_name);
        if(mode.equalsIgnoreCase("car")){
             System.out.println("enter the type");
             System.out.println("normal or luxury");
             String type = scan.nextLine();
             Hotel h = new Hotel(ht,des);
             Car c = new Car();
             Payment p = new Payment(100000);
             u.makeBooking(c, st, des, type, h,p);
        } 
        else if(mode.equalsIgnoreCase("Train")){
             System.out.println("enter the class");
             System.out.println("Genral , sleeper, AC");
             String type = scan.nextLine();
             Hotel h = new Hotel(ht,des);
             Train t = new Train();
             Payment p = new Payment(75000);
             u.makeBooking(t, st, des, type, h,p);
        }
        else if(mode.equalsIgnoreCase("Flight")){
             System.out.println("enter the class");
             System.out.println("ordinary , first class, VIP");
             String type = scan.nextLine();
             Hotel h = new Hotel(ht,des);
             Flight f = new Flight();
             Payment p = new Payment(1000000);
             u.makeBooking(f, st, des, type, h,p);
        }
        else{
            System.out.println("invalid Mode of transport");
        }
        scan.close();
    }
}
