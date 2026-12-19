package week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat mat = new Mat();
        System.out.println(mat.add(10, 20));
        System.out.println(mat.add(10, 20, 30));

    }
}


/*a
polymorphism


compileTime polymorphism (method overloading)
RunTime polymorphism (method overriding)


compileTime polymorphism (method overloading)
----------------
same class
method name should be same
return type should be same
no.of parameters should be different.
-----------------------------------------------------


RunTime polymorphism (method overriding)
------------
multiple classes
method should be same
return type should be same
no.of parameters should be same

 */