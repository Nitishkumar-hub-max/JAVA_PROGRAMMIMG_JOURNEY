
package ARRAY;

import java.util.Scanner;

public class Q02_Remove_Duplicates {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter array size:");
        int size = input.nextInt();

        int[] num = new int[size];
        int[] unique = new int[size];

        System.out.println("Enter array elements:");

        for (int i = 0; i < size; i++) {
            num[i] = input.nextInt();
        }

        int count = 0;

        for (int i = 0; i < size; i++) {

            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (num[i] == unique[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                unique[count] = num[i];
                count++;
            }
        }

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < count; i++) {
            System.out.print(unique[i] + " ");
        }

        input.close();
    }
}
