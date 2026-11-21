package stringQuestion;

import java.util.Scanner;

public class PalindromeString {

    public  static  void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String  name = sc.nextLine();
        
        String result = "";
        
        int start = 0;
        int end = name.length()-1;
        
        char [] ch = name.toCharArray();
        
        while(start<end){
            
            if(ch[start] == ch[end]){
                start++;
                end--;
            } else {
                result = "Not  Palindrome";
                break;
            }

            if(result.isEmpty()){
                result = "is  Palindrome";
            }
        }

        System.out.println("String  "+ result);
    }
}
