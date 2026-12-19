package week2;
class Baby {
    String name;

    Baby(String name) {
        this.name = name;
    }

}

public class constructorExample {
    public static void main(String[] args) {
        Baby obj = new Baby("abhi");
        System.out.println(obj.name);

    }


}

/*
constructor

it is a special type of method (but not a method)
no return type
name should be same as class name
it is used to initialize an object
it is called when an object is created
 */
