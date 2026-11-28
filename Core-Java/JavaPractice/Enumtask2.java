enum OrderStatus{
    CREATED(1, "Order created"),
SHIPPED(2,"Order shipped"),
DELIVERED(3,"Order delivered"),
CANCELLED(4,"Order cancelled");

private OrderStatus(int code, String message) {
    this.code = code;
    this.message = message;
}
private int code;
private String message;

public void displayStatus(){
    System.out.println("Status: "+this.name());
    System.out.println("Code: "+this.code);
    System.out.println("message: "+this.message);
}
}
public class Enumtask2 {
    public static void main(String[] args) {
        for(OrderStatus st:OrderStatus.values()){ 
            // System.out.println(st);
        // OrderStatus.
        st.displayStatus();
        }
    }
}
