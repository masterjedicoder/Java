package Basics.GenericsBasics;

public class Generics {
    public static void main(String[] args) {

        Printer<Integer> intprinter = new Printer<>(23);
        intprinter.print();

        Printer<Double> doubleprinter = new Printer<>(33.5);
        doubleprinter.print();

        Printer<String> stringprinter = new Printer<>("Hey");
        stringprinter.print();

        Printer<Boolean> bolPrinter = new Printer<>(true);
        bolPrinter.print();

        Printer<Long> longPrinter = new Printer<>(89898988998L);
        longPrinter.print();

        Printer<Character> charPrinter = new Printer<>('A');
        charPrinter.print();

        Printer<Float> floatPrinter = new Printer<>(732443.5463f);
        floatPrinter.print();

        //Printer<Byte> bytePrinter = new Printer<>();
        //bytePrinter.print();

    }


}