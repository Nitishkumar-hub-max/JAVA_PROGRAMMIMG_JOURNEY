
package STRING;

import java.util.*;

public class Q03_Reverse_Stringbuilder {

    public static void reverseString(StringBuilder sb) {

        for (int i = 0; i < sb.length() / 2; i++){

            int front = i;
            int back = sb.length() - 1 - i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
        }

        System.out.println("Reversed String: " + sb);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = input.next();

        StringBuilder sb = new StringBuilder(str);

        reverseString(sb);

        input.close();
    }
}
