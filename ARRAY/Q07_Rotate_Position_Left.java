
import java.util.*;

public class Q07_Rotate_Position_Left {

    public static void rotateOnePositionLeft(int[] arr, int num) {
        int temp=arr[0];
        for (int i = 0; i < num-1; i++) {
            arr[i]=arr[i+1];

            
        }
        arr[num-1]=temp;
        
        
        

            
        
      

        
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
        rotateOnePositionLeft(arr, num);
        System.out.println("newArray="+ Arrays.toString(arr));
        
        

        input.close();
    }
}

