package transport;

public class Car extends Transport {
    @Override
    public void book(String from, String to,String type) {
        System.out.println("Car booked from " + from + " to " + to+ " Type "+ type);
    }
}
