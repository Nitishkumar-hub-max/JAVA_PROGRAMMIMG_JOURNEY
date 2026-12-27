
import java.util.*;

public class Q06_Even_Odd {

    public static void Even_odd(int[] arr, int num) {
        int evenCount=0;
        int oddCount=0;

        for (int i = 0; i < num; i++) {
            if(arr[i]%2==0){
                evenCount++;
            }
            else{
                oddCount++;
            }

            
        }
        System.out.println("Number of Even in Array:"+evenCount);
        System.out.println("Number of Odd in Array:"+oddCount);

        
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
        Even_odd(arr, num);
        

        input.close();
    }
}

