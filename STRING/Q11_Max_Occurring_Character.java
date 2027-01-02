package STRING;

import java.util.*;

public class Q11_Max_Occurring_Character {

    public static void maxOccurring(String str) {

        boolean[] visited = new boolean[str.length()];

        int maxCount = 0;
        char maxChar = ' ';

        for (int i = 0; i < str.length(); i++) {

            if (visited[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                    visited[j] = true;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                maxChar = str.charAt(i);
            }
        }

        System.out.println("Most Occurring Character = " + maxChar);
        System.out.println("Frequency = " + maxCount);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = input.nextLine();

        maxOccurring(str);

        input.close();
    }
}