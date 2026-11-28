@FunctionalInterface
interface validator {
boolean validate(int age);
}
public class FunctionalInterfaceTask2 {
    static void checkAge(int age,validator v){
            if(v.validate(age)){
                System.out.println("Eligible");
            }
            else{
                System.out.println("Not eligible");
            }
        }
        
    public static void main(String[] args) {
        checkAge(20,new validator() {
            @Override
            public boolean validate(int age){
                return age>=18;
            }
        } );
         checkAge(11, age->age>=18 );
    
}
}