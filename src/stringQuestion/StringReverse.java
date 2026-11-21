package stringQuestion;

import java.util.Scanner;

public class StringReverse {

    public static void main(String[] args){

        Scanner sc =  new Scanner(System.in);

        String name ;
        System.out.println("Enter the String");
        name = sc.nextLine();

        System.out.println("Reverse String are: ");

        int count =0;
        char[] ch = name.toCharArray();
        for(char c : ch){
            count++;
        }
        System.out.println("String Length  is: "+count);

//        int start =0;
//        int end  = count-1;
//        while (start<end){
//            char temp = ch[start];
//            ch[start] = ch[end];
//            ch[end] = temp;
//
//            start++;
//            end--;
//        }

        //  Without Third Variable Used


        for (int i = 0; i < count / 2; i++) {

            ch[i] = (char) (ch[i] + ch[count - 1 - i]);

            ch[count - 1 - i] = (char) (ch[i] - ch[count - 1 - i]);

            ch[i] =  (char) (ch[i] - ch[count - 1 - i]);
        }

        for(char c : ch){
            System.out.print(c+"");
        }
    }
}
