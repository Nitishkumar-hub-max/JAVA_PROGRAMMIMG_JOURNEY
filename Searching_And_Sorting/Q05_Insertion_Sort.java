package Searching_And_Sorting;
import java.util.*;

public class Q05_Insertion_Sort {

    public static void insertionSort(int[] arr) {
        for(int i=1;i<arr.length;i++){
            int currElement=arr[i];
            int j=i-1;
            while(j >= 0 && currElement <arr[j]){
                arr[i+1]=arr[i];
                j--;
            }
            arr[i]=currElement;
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
        

      


        input.close();
    }
}

