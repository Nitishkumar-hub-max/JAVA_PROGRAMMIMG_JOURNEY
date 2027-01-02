
package STRING;

import java.util.*;

public class Q06_Count_Freq_Each_Char {

    public static void frequencyOfEachChar(String str) {

        boolean[] visited = new boolean[str.length()];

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

            System.out.println(
                "Frequency of " + str.charAt(i) + " = " + count
            );
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = input.nextLine();

        frequencyOfEachChar(str);

        input.close();
    }
}
