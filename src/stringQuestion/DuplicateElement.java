package stringQuestion;

import java.util.Scanner;

public class DuplicateElement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String items = sc.nextLine();

        char[] ch = items.toCharArray();

        StringBuilder duplicateElement = new StringBuilder();

//        for (int i = 0; i < ch.length - 1; i++) {
//            for (int j = i+1; j<ch.length; j++){
//                if (ch[i] == ch[j]) {
//                    duplicateElement.append(ch[j]).append(" ");
//                }
//            }



        // Shorted Characters Arrays
        for (int i = 0; i < ch.length - 1; i++) {
            if(ch[i] == ch[i+1]){
                if(i== 0 || ch[i]!= ch[i-1]) {
                    duplicateElement.append(ch[i]).append(" ");
                }
            }else{
                continue;
            }
        }

        System.out.println("Duplicate Elements are: " + duplicateElement);

        sc.close();
    }
}
