
package STRING;

import java.util.*;

public class Q10_First_Repeating {

    public static void firstRepeating(String str) {
        for (int i = 0; i < str.length(); i++) {

            int count = 0; 

            for (int j = 0; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (count>1) {

                System.out.println(
                    "First Repeating: " + str.charAt(i)
                );

                return; // Stop after finding the first character
            }
        }

        System.out.println("No repeating character.");
    }


        

    

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = input.nextLine();

        firstRepeating(str);

        input.close();
    }
}
