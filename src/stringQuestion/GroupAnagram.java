package stringQuestion;

import java.util.Scanner;

public class GroupAnagram {
    public  static  void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        String s1;
        String s2;
        System.out.println("Enter the First String");
        s1 = sc.nextLine();

        System.out.println("Enter the Second  String");
        s2 = sc.nextLine();

        boolean isValidOrNot = true;

        int[] freq = new int[256];


        if(s1.length() != s2.length()){
            isValidOrNot = false;
        }else {
            int i = 0;
            while (i < s1.length()) {
                freq[s1.charAt(i)]++;
                freq[s2.charAt(i)]--;
                i++;
            }
        }

        for (int j=0; j<freq.length; j++){
            if(freq[j]!=0){
                isValidOrNot = false;
                break;
            }
        }

        if(isValidOrNot){
            System.out.println("Is a Anagram..");
        }else{
            System.out.println("Not a Anagram");
        }
    }
}
