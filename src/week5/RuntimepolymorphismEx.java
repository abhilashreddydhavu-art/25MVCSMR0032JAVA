package week5;

class AbhiDad{
    void laddu() {
        System.out.println("MeghanDad won");
    }

}
class Abhi extends AbhiDad {
    void laddu() {
        System.out.println("Abhi won");
    }

}

public class RuntimepolymorphismEx {
    public static  void main(String[] args) {


   //     MeghanaDad obj1 = new Meghana();
       Abhi obj2= new Abhi();

        AbhiDad obj = new Abhi();
        obj.laddu();

    }
}

/*
MeghanaDad obj = new Meghana();
reference          actual object
 */
