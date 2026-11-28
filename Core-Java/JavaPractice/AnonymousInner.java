package Examples;
class Animal{
    public void sound(){
        System.out.println("Animal Makes a sound");

    }
}
/**
 * AnonymousInner
 */
public class AnonymousInner {

    public static void main(String[] args) {
        Animal dog=new Animal(){
            public void sound(){
                System.out.print("Dog makes sound");
            }
        };
        dog.sound();
    }
}