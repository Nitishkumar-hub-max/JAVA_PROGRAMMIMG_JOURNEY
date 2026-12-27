
import java.util.*;

public class Q08_Occurance_Of_Element {

    public static void findFrequency(int[] arr, int num) {

        boolean visited[] = new boolean[num];

        for (int i = 0; i < num; i++) {

            if (visited[i]) {
                continue;
            }

            int count = 0;

            for (int j = 0; j < num; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println("Occurance of " + arr[i] + " = " + count);
        }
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

        findFrequency(arr, num);

        input.close();
    }
}
