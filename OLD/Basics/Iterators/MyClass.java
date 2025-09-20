package Basics.Iterators;

//import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class MyClass {
    public static void main(String[] args) {
        // ArrayList, HashSet
        HashSet<String> foods = new HashSet<String>();
        foods.add("Pizza");
        foods.add("Ice Cream");
        foods.add("Noodels");


        Iterator<String> it = foods.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

    } 
}
