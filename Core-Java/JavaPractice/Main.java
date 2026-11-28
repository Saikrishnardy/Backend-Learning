package Examples;
abstract class Employee {
  
 String name;

    Employee(String name) {
        this.name = name;
    }

    abstract int calculateSalary();

    public void displayRole() {
        System.out.println("Employee: " + name);
    }
}

    class Devloper extends Employee {
        String name;
        int baseSalary;

        Devloper(String name, int baseSalary) {
           super(name);
            this.baseSalary = baseSalary;
        }

        int calculateSalary() {
            return this.baseSalary;
        }
    }

    class Manager extends Employee {
        String name;
        int baseSalary;
        int bonus;

        Manager(String name, int baseSalary, int bonus) {
          super(name);
            this.baseSalary = baseSalary;
            this.bonus = bonus;
        }

        int calculateSalary() {
            return this.baseSalary + this.bonus;
        }
    }



public class Main {
    public static void main(String[] args) {
        Employee dev=new Devloper("sai",5000);
        Employee man=new Manager("vijay",6000,1000);
       dev.displayRole();
        System.out.println(dev.calculateSalary());
        man.displayRole();
        System.out.println(man.calculateSalary());
    }
}
