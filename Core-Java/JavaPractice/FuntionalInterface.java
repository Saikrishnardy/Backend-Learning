@FunctionalInterface
interface Calculator{
    int calculate(int a,int b);
}
public class FuntionalInterface {
    public static void main(String[] args) {
        Calculator addition=new Calculator() {
    public int calculate(int a,int b){
return a+b;
    }
        };
         Calculator multiplication=new Calculator() {
    public int calculate(int a,int b){
return a*b;
    }
        };
         Calculator subtraction=new Calculator() {
    public int calculate(int a,int b){
return a-b;
    }
        };
        System.out.println(addition.calculate(10, 5));
System.out.println(subtraction.calculate(10, 5));
System.out.println(multiplication.calculate(10, 5));
    }
}
