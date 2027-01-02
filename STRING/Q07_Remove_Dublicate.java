
package STRING;

import java.util.*;

public class Q07_Remove_Dublicate {

    public static void removeDublicate(String str) {

        String newString = "";

        for (int i = 0; i < str.length(); i++) {

            boolean found = false;

            for (int j = 0; j < newString.length(); j++) {

                if (str.charAt(i) == newString.charAt(j)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                newString = newString + str.charAt(i);
            }
        }

        System.out.println("String after removing duplicates: " + newString);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = input.nextLine();

        removeDublicate(str);

        input.close();
    }
}
