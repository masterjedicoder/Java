package Basics.Reflection;

import java.lang.reflect.Field;

public class Main {
    public static void main(String[] args) {
        Cat myCat = new Cat("Stella", 6);
        Field[] catFields = myCat.getClass().getDeclaredFields();

        for(Field field : catFields) {
                if(field.getName().equals("name")) {
                field.setAccessible(true);
                //field.set(myCat, "Archedemmenilalias");
            }
        }
        ;
    }
}