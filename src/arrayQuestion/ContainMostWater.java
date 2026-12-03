package arrayQuestion;

import java.util.Scanner;

public class ContainMostWater {
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        int size;
        System.out.println("Enter the size of the arrays: ");
        size = sc.nextInt();

        int arr[] = new int[size];
        System.out.println("Enter the Element of the arrays: ");

        for (int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }


        System.out.println("Contains Most Waters: ");

    }
}