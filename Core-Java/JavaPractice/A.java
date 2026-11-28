package Examples;
public class A {
    private int a=3;
    public void show(){
            System.out.println("outer");
        }

    public class B{
        public void show(){
            System.out.println("inner");
        }
    }
}