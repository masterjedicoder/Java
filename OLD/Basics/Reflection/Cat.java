package Basics.Reflection;

public class Cat {

    private final String name;
    private int age;

    public Cat(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int Age) {
        this.age = age;
    }

    public void meow() {
        System.out.println("Meow");
    }

    private void thisIsPrivate() {
        System.out.println("How did you call this??");
    }
    
    public static void publicStaticMethod() {
        System.out.println("I am public and static!");
    }
    
    private static void privateStaticMethod() {
        System.out.println("Hey, I am private and static!");
    }
    
}
