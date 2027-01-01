class Employee{
    int id;
    String name;
    double salary;

    public Employee(int id, double salary, String name) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display(){
        System.out.println("ID:" +id);
        System.out.println("Name:" +name);
        System.out.println("Salary:" +salary);
    }
}


public class EmployeeDemo {
    static void main() {
        Employee e1=new Employee(1,30000,"sai");
        Employee e2=new Employee(1,40000,"Teja");
        Employee e3=new Employee(1,50000,"john");

        e1.display();
        e2.display();
        e3.display();

    }
}
