interface Calculator{
    int calculate(int a,int b);
}
@FunctionalInterface
interface Validator{
    boolean validate(int age);

}
public class LamdaT1 {
static void checkAge(int age,Validator validator){
    if(validator.validate(age)){
        System.out.println("elegible");

    }else{
        System.out.println("Not - eligble");
    }
}
    public static void main(String[] args) {
        Calculator add=(a,b)->a+b;
        Calculator sub=(a,b)->{
            int ans=a-b;
            return ans;
        };
        Calculator calculate=(a,b)->{
            int addition=a+b;
            int mulby2=addition*2;
            System.out.println("Calculating");
            return mulby2;
        };
        Calculator mul=(a,b)->a*b;
        checkAge(10,(a)->a>=18);
        System.out.println(add.calculate(23,4));
        System.out.println(mul.calculate(23,2));
        System.out.println(sub.calculate(23,2));
        System.out.println(calculate.calculate(2,3));
    }
}
