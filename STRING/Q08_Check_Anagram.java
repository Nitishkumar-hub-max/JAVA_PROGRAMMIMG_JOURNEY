
package STRING;

import java.util.*;

public class Q08_Check_Anagram {

    public static void checkAnagram(String s1, String s2) {

        if (s1.length() != s2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        boolean[] visited = new boolean[s2.length()];

        for (int i = 0; i < s1.length(); i++) {

            boolean found = false;

            for (int j = 0; j < s2.length(); j++) {

                if (s1.charAt(i) == s2.charAt(j) && !visited[j]) {

                    visited[j] = true;
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Not Anagram");
                return;
            }
        }

        System.out.println("Anagram");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first String:");
        String s1 = input.next();

        System.out.println("Enter the second String:");
        String s2 = input.next();

        checkAnagram(s1, s2);

        input.close();
    }
}
