package Examples;
abstract class Payment{
    abstract void pay(double amount);
    void paymentSuccessful(){
        System.out.println("Payment completed successfully");
    }
}
class UPIPayment extends Payment{
void pay(double amount){
    System.out.println("Paid ₹ "+amount+" using UPI");
}
}
class CardPayment extends Payment{
void pay(double amount){
    System.out.println("Paid ₹ "+amount+" using Card");
}
}
public class Task2 {
   public static void main(String[] args) {
    Payment p1=new UPIPayment();
    Payment p2=new CardPayment();
    p1.pay(500);
p1.paymentSuccessful();

p2.pay(1000);
p2.paymentSuccessful();

   } 
}
