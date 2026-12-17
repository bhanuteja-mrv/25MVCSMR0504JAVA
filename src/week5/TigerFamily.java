package week5;
class Sherni{
    void eatinggame(){
        System.out.println("sherni won");
    }


}
class pulibidda extends Sherni{
    void eatinggame(){
        System.out.println("pulibida won");
    }


}
class pulichinnabidda extends pulibidda{
    void eatinggame(){
        System.out.println("pulichinnabiddabida won");
    }
    void ladugame(){
        System.out.println("pulichinnabiddabida ladu won");
    }


}

public class TigerFamily {
    public static void main(String[] args) {
        Sherni obj=new pulichinnabidda();
        obj.eatinggame();


    }
}
