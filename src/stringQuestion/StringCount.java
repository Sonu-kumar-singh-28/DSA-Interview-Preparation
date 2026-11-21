package stringQuestion;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class StringCount {
    public static void main(String[] args) {

        Scanner sc  = new Scanner(System.in);
        // String Count
        String values;

        System.out.println("<------------Enter the Strings ----------->");
        values = sc.nextLine();
        System.out.println("==============================");
        System.out.println(values);

        System.out.println("Count Of the String");

        int count = 0;

        char[] ch = values.toCharArray();

        for(char c :ch){
            count++;
        }


        System.out.println("Count Of the String is :"+count);
    }
}