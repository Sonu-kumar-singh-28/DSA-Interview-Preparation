package arrayQuestion;

import java.util.Scanner;

public class DuplicateElement {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        int size;
        System.out.println("Enter the size of the arrays");
        size = sc.nextInt();
        
        int [] arr = new int[size];


        System.out.println("Enter the Element of the arrays : ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        
        int duplicateElement = -1;
        
        System.out.println("Duplicate Contains Arrays");
        
        for (int i=0; i<arr.length-1; i++){
            
            int count =0;
            for (int j=0; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }
            if(count >= 1){
                duplicateElement = arr[i];
            }
        }

        if (duplicateElement != -1) {
            System.out.println("Duplicate Element is: " + duplicateElement);
        } else {
            System.out.println("No duplicate element found.");
        }

    }
}
