import java.util.*;
public class Q02_Array_Outbound {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the size of array:");
        int size=input.nextInt();
        int[] arr= new int[size];
        System.out.println("Enter the array element:");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("Enter the array index that you want to access:");
            int index=input.nextInt();
        try{
            System.out.println("Element:"+arr[index]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid index.");

        }
        finally{
            System.out.println("Program is completed!!");
        }

        input.close();
        
       
    
        
    }
    
}
