package Basics.Polymorphism;

class Bird {
    public void sing() {
        System.out.println("Tweet Tweet Tweet");

    }
}

class Robin extends Bird{
    public void sing() {
        System.out.println("Chirp Chirp");
    }
    
}

class Parrot extends Bird{
    public void sing() {
        System.out.println("Squaaaack!!!");
    }

}

public class Polymorphism {
    public static void main(String[] args) {
        Bird b = new Bird();
        b.sing();
        Robin r = new Robin();
        r.sing();
        Parrot p = new Parrot();
        p.sing();
    } 
}
