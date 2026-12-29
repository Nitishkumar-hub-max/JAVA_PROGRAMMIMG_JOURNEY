package Searching_And_Sorting;

import java.util.Scanner;

public class Q02_Binary_Searching {

    public static void binarySearching(int[] arr, int key, int size) {

        int start = 0;
        int end = size - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == key) {
                System.out.println("Element found at index: " + mid);
                return;
            }

            else if (arr[mid] < key) {
                start = mid + 1;
            }

            else {
                end = mid - 1;
            }
        }

        System.out.println("Element not found.");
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

        binarySearching(arr, key, num);

        input.close();
    }
}