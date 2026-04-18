package hotel;

public class Hotel {
    // File: hotel/Hotel.java
    private String name;
    private String location;

    public Hotel(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public void book() {
        System.out.println("Hotel " + name + " booked at " + location);
    }
}

