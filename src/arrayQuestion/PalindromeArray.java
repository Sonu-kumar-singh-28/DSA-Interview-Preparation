package arrayQuestion;

import java.util.Scanner;

public class PalindromeArray {
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int size;
        System.out.println("Enter the size of the arrays: ");
        size = sc.nextInt();

        int [] arr = new int[size];

        System.out.println("Enter the Element of The arrays ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        // Palindrome arrays
        System.out.println("Palindrome  String Result");

        int start =0;
        int end = arr.length-1;

        boolean isPalindrome = false;

        while (start<=end){
            if(arr[start] == arr[end]){

                isPalindrome = true;
                start++;
                end--;
            }else {
                isPalindrome = false;
                break;
            }
        }

        if(isPalindrome){
            System.out.println("Array is Palindrome");
        }else{
            System.out.println("Array are not Palindrome");
        }
    }
}
