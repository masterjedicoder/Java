package Basics.StaticnNon;

public class Static {
    public static void main(String[] args) {
        // Static Method: Class Itself
        Static2.sayHi();

        // Non-Static Method: Instsance of Class
        Static2 s = new Static2();
        s.sayHello();

    }

}
