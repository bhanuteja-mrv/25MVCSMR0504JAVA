package week4;
class Student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if(sid>0) {
            this.sid = sid;
        }
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}

public class EncapsulationEx {
    public static void main(String[] args) {
        Student obj=new Student();
//        obj.sname="bhanu";
//        obj.sid=-1011;
//        System.out.println();
        obj.setSid(-101);
        System.out.println(obj.sid);

    }

}
/*
encapsulation
binding data & methods together in an single entity
(to protect data through methods )
keep variables private,
access variables through methods(which are public)
 */