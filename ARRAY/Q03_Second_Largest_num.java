
import java.util.*;

public class Q03_Second_Largest_num {

    public static int Second_Largest_num(int[] Array, int num) {

        int largest = 0;
        int secondLargest = 0;

        for (int i = 0; i < num; i++) {

            if (Array[i] > largest) {

                secondLargest = largest;
                largest = Array[i];

            }
            else if (Array[i] > secondLargest && Array[i] != largest) {

                secondLargest = Array[i];

            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of elements in array:");
        int num = input.nextInt();

        int[] Array = new int[num];

        for (int i = 0; i < num; i++) {

            System.out.println("Enter element " + (i + 1) + " of array:");
            Array[i] = input.nextInt();

        }

        int result = Second_Largest_num(Array, num);

        System.out.println("Second Largest Number: " + result);

        input.close();
    }
}
