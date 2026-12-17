package week4;
class BhanuDad{
    int height(){
        return 6;


    }
}
class Bhanu extends BhanuDad{
    int height(){
        return 7;
    }


}

public class InheritanceEx {
    public static void main(String[] args) {
        Bhanu obj=new Bhanu();
        obj.height();
        System.out.println(obj.height());

    }
}

/*
inheritance
acquiring properties & methods from 1 class to another class
total 5
single
multi level
hierarchial
java doesnt support multiple & hybrid
 */
