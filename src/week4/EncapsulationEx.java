/*package week4;
class student{
    int sid;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if(sid>0) {
            this.sid = sid;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    String name;

}

public class encapsulationEx {
    public static void main(String[] args) {
        student obj =new student();
        obj.getSid()=-244;
        System.out.println();

    }
}
/*
Encapsulation
Binding data and method together in an single entity
(to protect data though methods)

keep variables private,
access variables through methods(which are public)
 */
package week4;

class Student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0) {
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
        obj.sname="siddhu";
        obj.sid=-101;
        System.out.println(obj.sid);
    }
}

/*
Encapsulation

Binding data & methods together in an single entity
(to protect data through methods)

keep variables private ,
access variables through methods (which are public)
 */