
interface Printable {
void print();
    
}
/**
 * Sacnnable
 */
interface Sacnnable {
void scan();
    
}
class Printer implements Printable ,Sacnnable{

    @Override
    public void print() {
       System.out.println("Printing doc...");
        
    }

    @Override
    public void scan() {
        System.out.println("Scaniing doc...");
        
    }

}
public class MultiInterface {
    public static void main(String[] args) {
        Printable p=new Printer();
        p.print();
        Sacnnable s=new Printer();
        s.scan();
    }
}
