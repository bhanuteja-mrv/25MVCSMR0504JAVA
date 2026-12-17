package week5;
class Bhanudad{
    void laddu(){
        System.out.println("won");
    }

}
class Bhanu extends Bhanudad{
    void laddu(){
        System.out.println("bhanu won");
    }
    void jumk(){
        System.out.println("lakme jumk");
    }


}

public class RuntimeEx {
    public static void main(String[] args) {
//        Bhanudad obj=new Bhanudad();
       Bhanu obj2=new Bhanu();
//
        Bhanudad obj=new Bhanu();
        obj.laddu();
        obj2.jumk();



    }

}
/*
Bhanudad obj=new Bhanu();
REFERENCE      ACTUAL OBJECT
 */
