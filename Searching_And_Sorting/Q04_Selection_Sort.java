package Searching_And_Sorting;
import java.util.*;

public class Q04_Selection_Sort {

    public static void selectionSort(int[] arr) {
        for(int i=0;i<arr.length-1;i++){
            int smallest=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[smallest]>arr[j]){
                    smallest=j;
                }
            }
            int temp=arr[smallest];
                arr[smallest]=arr[i];
                arr[i]=temp;
           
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
        selectionSort(arr);

      


        input.close();
    }
}
