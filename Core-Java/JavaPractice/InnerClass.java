package Examples;
class Employee{
    String name;
    int salary;
    
    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    class Address{
        String city;
        String state;
        
        public Address(String city, String state) {
            this.city = city;
            this.state = state;
        }

        void displayAddress(){
            System.out.println("Employee:"+name);
            System.out.println("Salary:"+salary);
            System.out.println("City: "+city);
            System.out.println("State: "+state);
        }
    }
}
public class InnerClass {

    public static void main(String[] args) {
        Employee emp=new Employee("Sai",20000);
        Employee.Address add=emp.new Address("Hyd","Telanagana");
        add.displayAddress();
    }
}
