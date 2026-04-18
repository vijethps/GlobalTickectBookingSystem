
package transport;

public class Train extends Transport {
    @Override
    public void book(String from, String to,String type) {
        System.out.println("Train booked from " + from + " to " + to +" Seat Allocation "+type);
    }
}