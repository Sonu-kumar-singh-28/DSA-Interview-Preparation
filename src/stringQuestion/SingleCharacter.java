package stringQuestion;

import java.util.Scanner;

public class SingleCharacter {
    public  static void main(String[] args){


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String name;
        name = sc.nextLine();

        char[] ch = name.toCharArray();
        int n = ch.length;

        char[] result = new char[n];

        int values = 0;
        for(int i=0; i<n; i++){
            int count =1;

            for(int j= i+1; j<n; j++){
                if(ch[i] == ch[j]){
                    count++;
                }
            }

            if(count == 1){
                result[values] = ch[i];
                values++;
            }
        }
        // Print The Result
        for(int i=0; i<values; i++){
            System.out.print(result[i]);
        }
    }
}