package week4;
class Mom{
    int height(){
        return 6;

    }

}
class sister extends Mom{

}
class brother extends Mom{

}

public class HierarEx {
    public static void main(String[] args) {
        brother obj=new brother();
        obj.height();
        System.out.println(obj.height());
        sister obj1=new sister();
        System.out.println(obj1.height());


    }
}
