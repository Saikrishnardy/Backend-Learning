package Examples;
/**
 * InnerAnonymousInterface
 */
interface Payment {
void pay(double amount);
void status();
    
}
// class Upi implements Payment{
//     public void pay(double amount){

//     }
// }
public class AnonymousInterface {

    public static void main(String[] args) {
        Payment upi=new Payment() {
            public void pay(double amount){
                System.out.println("Paid RS: "+amount+" using UPI");
            }
        
        public void status(){
System.out.print("Success");
        }
        
    
};
upi.pay(200);
upi.status();
    }
}