import java.util.*;

public class Q01_Find_Missing_num {

    public static int Find_Missing_num(int[] num, int size, int[] newArray) {

        for (int i = 0; i < size; i++) {
            newArray[i] = i + 1;
        }

        for (int i = 0; i < size; i++) {
            boolean found = false;

            for (int j = 0; j < num.length; j++) {
                if (newArray[i] == num[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return newArray[i];
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int size = input.nextInt();

        int[] num = new int[size - 1];
        int[] newArray = new int[size];

        System.out.println("Enter array elements:");

        for (int i = 0; i < size - 1; i++) {
            num[i] = input.nextInt();
        }

        int missing = Find_Missing_num(num, size, newArray);

        System.out.println("Missing number = " + missing);

        input.close();
    }
}