package Basics.GenericsBasics;

public class Printer <T>{
    
    T thingToPrint;

    public Printer(T thingtoPrint) {
        this.thingToPrint = thingtoPrint;
    }

    public void print() {
        System.out.println("");
        System.out.println(thingToPrint);
        System.out.println("");
    }
}
