package week4;
class varshithDad{
    int height(){
        return 6;
    }
}
class varshith extends varshithDad{
    int height(){
        return 7;
    }



}
public class InheritanceEx {
    public static void main(String[] args) {
        varshith obj =new varshith();
        System.out.println(obj.height());

    }

}
/*
Inheritance
acquiring properties and methods from 1 class to another class
total 5
single
multi level
hierarchal

java does not support multiple and hybrid

 */