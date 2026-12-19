package week4;
class mom{
    int height(){
        return 5;

    }
}
class sister extends mom{
    void hobby(){
        System.out.println("Drawing");
    }

}
class brother extends mom {
    int height(){
        return 7;

    }
    void hobby(){
        System.out.println("playing video games");
    }

}

public class HieraEx {
    public static void main(String[] args) {
        sister obj=new sister();
        System.out.println(obj.height());
        brother obj1=new brother();
        obj1.hobby();
        brother obj2=new brother();
        System.out.println(obj2.height());

    }
}