package Examples;
interface Payment{
    void pay(double amount);
    void refund(double amount);
}
class UPI implements Payment{
   public void pay(double amount){
System.out.println("paid rs: "+amount+" Using UPI");
    }
   public void refund(double amount){
System.out.println("refunded rs: "+amount+" to UPI");
    }
}
class Card implements Payment{
     public void pay(double amount){
System.out.println("paid rs: "+amount+" Using Card");
    }
   public void refund(double amount){
System.out.println("refunded rs: "+amount+" to Card");
    }
}
public class Interface {
    public static void main(String[] args) {
        Payment upi=new UPI();
        upi.pay(2000);
        upi.refund(2000);
        Payment card=new Card();
        card.pay(3000);
        card.refund(3000);
    }
}
