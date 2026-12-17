package week4;
class bhaskar{
    int asset(){
        return 100000;
    }

}
class bhargav extends bhaskar{
    int asset(){
        return 700000;
    }
}

public class AssetEx {
    public static void main(String[] args) {
        bhaskar obj=new bhaskar();
        obj.asset();
        System.out.println(obj.asset());

        bhargav obj1 = new bhargav();
        System.out.println(obj1.asset());

    }
}
