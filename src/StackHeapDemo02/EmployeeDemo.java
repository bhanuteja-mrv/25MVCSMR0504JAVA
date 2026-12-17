package StackHeapDemo02;
class Employee{
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display(){
        System.out.println("ID:"+id);
        System.out.println("NAME:"+name);
        System.out.println("SALARY:"+salary);
        System.out.println("-----------------");
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee(1,"bhanu", 30000);
        Employee e2 = new Employee(2,"akshay",40000);
        Employee e3 = new Employee(3,"sravan",50000);
        e1.display();
        e2.display();
        e3.display();

    }

}
