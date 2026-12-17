package week4;
class Tiger{
    void eat(){
        System.out.println("simple eating");
    }
    void eat(String Chiken){
        System.out.println(Chiken);
    }
    void eat(int water){
        System.out.println(water);
    }
}


public class AnimalEx {
    public static void main(String[] args) {
        Tiger obj=new Tiger();
        obj.eat();
        obj.eat("sugun chiken");
        obj.eat(100);

    }
}
