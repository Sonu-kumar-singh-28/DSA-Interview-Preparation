package stringQuestion;

import java.util.Scanner;

public class ReverseString {
    public  static  void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String name = sc.nextLine();

        char[] ch = name.toCharArray();

        int start =0;
        int end = name.length()-1;

        while (start<=end){
            char temp =  ch[start];
            ch[start] = ch[end];
            ch[end] = temp;

            start++;
            end--;
        }

        for(int i=0; i<name.length(); i++){
            System.out.print(ch[i]);
        }


    }
}

