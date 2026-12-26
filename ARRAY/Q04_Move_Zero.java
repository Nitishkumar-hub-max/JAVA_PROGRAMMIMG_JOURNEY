
import java.util.*;

public class Q04_Move_Zero {

    public static void moveZero(int[] arr, int num) {

        int index = 0;

        for (int i = 0; i < num; i++) {

            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        while (index < num) {
            arr[index] = 0;
            index++;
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

        moveZero(arr, num);

        System.out.println("Updated Array: " + Arrays.toString(arr));

        input.close();
    }
}
