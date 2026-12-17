package week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10, 30));
        System.out.println(obj.add(10, 30, 40));

    }
}
/*
polymorphism -2 types
compiletime polymorphism(method overloaded)
runtime polymorphism(method overriding)
compiletime polymorphism
-------------------------
same class
method name should be same
return type should be same
no of parameters should be different
----------------------------------------
runtime polymorphism(method overriding)
-------------------------------------------
multiple classes
method name should be same
return type should be same
no of parameters should be same

 */
