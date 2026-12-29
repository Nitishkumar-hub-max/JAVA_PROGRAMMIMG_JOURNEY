
package STRING;

import java.util.Scanner;

public class Q01_Reverse_String {
   public Q01_Reverse_String() {
   }

   public static void reverseString(String var0) {
      for(int var1 = var0.length() - 1; var1 >= 0; --var1) {
         System.out.print(var0.charAt(var1));
      }

   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter a string:");
      String var2 = var1.next();
      reverseString(var2);
      var1.close();
   }
}

