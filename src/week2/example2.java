package week2;

class baby {
    String name;

    baby(String name) {
        this.name = name;
    }
}

public class example2 {
    public static void main(String[] args) {
        baby obj = new baby("bhanu");

        System.out.println(obj.name);
    }
}