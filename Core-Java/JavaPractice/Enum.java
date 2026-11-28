enum OrderStatus {
    CREATED,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}
class Order{
    int orderId;
    String customerName;
    OrderStatus status;
    public Order(int orderId, String customerName, OrderStatus status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.status = status;
    }
    void processOrder(){
        switch (this.status) {
            case CREATED:
              System.out.println("Order has been created");  
                break;
  case CONFIRMED:
              System.out.println("Order has been confirmed");  
                break;
                case SHIPPED:
              System.out.println("Order is on the way");  
                break;
                case DELIVERED:
              System.out.println("Order delivered successfully");  
                break;      
            default:
                System.out.println("Order has been cancelled");
                break;
        }
    }
    void displayOrder(){
        System.out.println("Order ID: "+this.orderId);
        System.out.println("Customer: "+this.customerName);
        System.out.println("status:"+this.status);
    }

}
public class Enum {
    public static void main(String[] args) {
        Order o1 = new Order(101, "Sai", OrderStatus.SHIPPED);
Order o2 = new Order(102, "Vijay", OrderStatus.DELIVERED);
Order o3 = new Order(103, "Rahul", OrderStatus.CANCELLED);
o1.displayOrder();
o1.processOrder();
o2.displayOrder();
o2.processOrder();
o3.displayOrder();
o3.processOrder();
    }
}
