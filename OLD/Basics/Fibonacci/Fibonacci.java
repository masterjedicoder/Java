package Basics.Fibonacci;

import java.util.Scanner;

public class Fibonacci {
   public static long[] fibonacciCache;
   public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      System.out.println("Please Enter The Number Place That You Want To Count Up To: ");
      Integer input = scan.nextInt();

      int n = input;

      fibonacciCache = new long[n + 1];

      for (int i = 0; i <= n; i++) {
      System.out.print(fibonacci(i) + ", ");
      }

      scan.close();

   }

   private static long fibonacci(int n) {
      if (n <= 1) {
         return n;
      }

      if (fibonacciCache[n] != 0) {
         return fibonacciCache[n];
      }

      long nthFibonacciNumber = (fibonacci(n - 1) + fibonacci(n - 2));
      fibonacciCache[n] = nthFibonacciNumber;

      return nthFibonacciNumber ;
   }
}
