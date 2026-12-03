package stringQuestion;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class LongestSubString {
    public  static  void main(String[] args){
        // Without No repeating Characters..
        HashSet<Character> set = new HashSet<>();
        Scanner sc =  new Scanner(System.in);
        String s1;
        System.out.println("Enter the First String");
        s1 = sc.nextLine();


        int left =0;
        int maxLength =0;

        int stringIs =0;

        for(int start  =0; start<s1.length(); start++){
            while (set.contains(s1.charAt(start))){
                set.remove(s1.charAt(left));
                left++;
            }
            set.add(s1.charAt(start));

            int lengthString = start-left+1;
            if(lengthString>maxLength){
                maxLength  =  lengthString;
                stringIs = left;

            }
        }

        System.out.println("Longest  Length String is "+maxLength);
        System.out.println("Longest Substring: " +
                s1.substring(stringIs, stringIs + maxLength));
    }
}