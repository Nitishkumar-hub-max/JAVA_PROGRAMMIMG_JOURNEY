package Searching_And_Sorting;

import java.util.*;

public class Q01_Linear_Searching {

    public static void linearSearch(int[] arr, int size, int key) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (key == arr[i]) {
                System.out.println("Element is found at index: " + i);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Element is not found.");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int num = input.nextInt();

        int[] arr = new int[num];

        for (int i = 0; i < num; i++) {
            System.out.println("Enter element " + (i + 1) + " of array:");
            arr[i] = input.nextInt();
        }

        System.out.println("Enter the element you want to find:");
        int key = input.nextInt();

        linearSearch(arr, num, key);

        input.close();
    }
}