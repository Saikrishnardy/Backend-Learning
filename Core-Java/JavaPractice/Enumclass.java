
enum PaymentStatus{
PENDING(1,"Payment is pending"),
SUCCESS(2, "Payment successful"),
FAILED(3,"Payment failed"),
REFUNDED(4,"Payment refunded");
private int id;
private String message;
private PaymentStatus(int id,String message) {
this.id=id;
this.message=message;
}
public int getCode(){
    return this.id;
}
public String getMessage(){
    return this.message;
}
}


public class Enumclass {
    public static void main(String[] args) {
        System.out.println(PaymentStatus.SUCCESS.getCode());
System.out.println(PaymentStatus.SUCCESS.getMessage());
    }
}
