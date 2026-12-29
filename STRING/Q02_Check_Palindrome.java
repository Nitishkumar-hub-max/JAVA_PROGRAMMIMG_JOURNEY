package STRING;

import java.util.*;

public class Q02_Check_Palindrome {
    

    public static void checkPalindrome(String word) {
        String reverse="";
        for(int i=word.length()-1;i>=0;i--){
           reverse = reverse + word.charAt(i);

        }

            
            

        
        if(reverse.equals(word)){
            System.out.println("It is palindrome.");
        }
        else{
            System.out.println("It is not palindrome.");
        }

        

        
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string:");
        String word = input.next();

        checkPalindrome(word);
        

        input.close();

    

        
    }
}