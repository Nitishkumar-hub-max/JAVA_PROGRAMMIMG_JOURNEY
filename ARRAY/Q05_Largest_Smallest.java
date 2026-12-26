
import java.util.*;

public class Q05_Largest_Smallest {

    public static void findLargestSmalleat(int[] arr, int num) {

        int largest = arr[0];
        int smallest = arr[0];

        for (int i = 1; i < num; i++) {

            if (arr[i] > largest) {
                largest = arr[i];
            }

            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println("Largest = " + largest);
        System.out.println("Smallest = " + smallest);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of elements in array:");
        int num = input.nextInt();

        int[] arr = new int[num];

        for (int i = 0; i < num; i++) {

            System.out.println("Enter element " + (i + 1) + " of array:");
            arr[i] = input.nextInt();
        }

        findLargestSmalleat(arr, num);

        input.close();
    }
}
