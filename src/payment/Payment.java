
package payment;

public class Payment {
    double amount;
    public Payment(double amount){
        this.amount = amount;
    }
    public void pay() {
        System.out.println("Payment of $" + amount + " completed successfully!");
    }
}
