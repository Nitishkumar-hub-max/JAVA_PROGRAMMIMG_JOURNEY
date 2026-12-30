package Searching_And_Sorting;
import java.util.*;

public class Q03_Bubble_Sort {

    public static void bubbleSort(int[] arr) {
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }
            
            }
           
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(+arr[i]+"");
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

      bubbleSort(arr);


        input.close();
    }
}