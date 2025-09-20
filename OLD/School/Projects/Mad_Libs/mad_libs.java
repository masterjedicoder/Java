package School.Projects.Mad_Libs;

import java.util.Scanner;

public class mad_libs {
    public static void main(String[] args) {
        System.out.println("\u001B[1m" + "Inspired by 'The Disastrous Life of Saiki K'\n");
        Scanner scan = new Scanner(System.in);
        String adj1, name, adverb1, adj2, adverb2, adj3, adj4, adj5;

        System.out.print("Input the first adjective: ");
        adj1 = scan.nextLine();
        System.out.print("Input a name: ");
        name = scan.nextLine();
        System.out.print("Input an adverb: ");
        adverb1 = scan.nextLine();
        System.out.print("Input the second adjective: ");
        adj2 = scan.nextLine();
        System.out.print("Input another adverb: ");
        adverb2 = scan.nextLine();
        System.out.print("Input the third adjective: ");
        adj3 = scan.nextLine();
        System.out.print("Input the fourth adjective: ");
        adj4 = scan.nextLine();
        System.out.print("Input the fifth adjective: ");
        adj5 = scan.nextLine();

        System.out.println();
        
        System.out.printf("One day, Saiki, a %s high school student with psychic powers, was walking to school.\n", adj1);
        System.out.printf("Suddenly, he noticed his classmate, %s, acting %s.\n", name, adverb1);
        System.out.printf("Using his psychic ability to read minds, Saiki realized that %s was planning a %s surprise party.\n", name, adj2);
        System.out.printf("Despite his %s feelings about surprises, Saiki decided to act %s, using his psychic powers to avoid any mishaps.\n", adj3, adverb2);
        System.out.printf("At the end of the day, the party was a %s success, and everyone, including Saiki, had a %s time, all thanks to Saiki’s psychic abilities.\n", adj4, adj5);
    }
}
