
package STRING;

import java.util.*;

public class Q04_Count_Frequency {

    public static void countFrequency(String str, char character) {

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == character) {
                count++;
            }
        }

        System.out.println("Frequency: " + count);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = input.next();

        System.out.println("Enter a character:");
        char character = input.next().charAt(0);

        countFrequency(str, character);

        input.close();
    }
}
