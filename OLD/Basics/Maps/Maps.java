package Basics.Maps;

import java.util.Map;
import java.util.HashMap;

public class Maps {
    public static void main(String[] args) {
        Map<Integer, String> goat = new HashMap<Integer, String>();

        goat.put(10, "Messi");
        goat.put(7, "Ronaldo");
        goat.put(23, "Bheckam");
        
        System.out.println(goat);
        
        goat.remove(23);
        
        System.out.println(goat);

        
    
    }
}
