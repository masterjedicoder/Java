package School.Projects.Pyramid_main;

import java.util.Scanner;

public class main{
   public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);
       System.out.print("Enter Number Of Rows: ");
       Integer END = scan.nextInt();
       scan.close();
       for(int i = 1; i <= END; i++) {
         for(int j = 0; j < i; j++) {
            System.out.print("* ");
         }
         System.out.println(" ");
      }
;
   }
}