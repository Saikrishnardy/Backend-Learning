package Examples;
abstract class Shape{
    abstract void draw();
}
public class AbstractExample{
    public static void main(String[] args) {
        Shape circle=new Shape(){
public void draw(){
    System.out.println("Drawing Circle");
}
        };
        Shape rectangle=new Shape() {
            public void draw(){
                System.out.println("Drawing rectangle");
            }
        };
        circle.draw();
        rectangle.draw();
    }
}
