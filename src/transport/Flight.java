
package transport;

public class Flight extends Transport {
    @Override
    public void book(String from, String to,String type) {
        System.out.println("Flight booked from " + from + " to " + to+" Seat Allocation "+ type);
    }
}