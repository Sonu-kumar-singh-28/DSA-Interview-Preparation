package arrayQuestion;

import java.util.Scanner;

public class SingleElement {
    public static void main(String[] args){

        //Single Element
        Scanner sc = new Scanner(System.in);

        int value ;
        System.out.println("Enter The Values: ");
        value = sc.nextInt();

        int[] arr = new int[value];


        System.out.println("Enter the Element Array");
        for (int i=0; i<value; i++){
            arr[i] = sc.nextInt();
        }

        int [] result  = new int[100];

        int resultCount =0;

        for(int i=0;  i<arr.length; i++){

            int count =0;
            for(int j=0; j<arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if(count==1){
                result[resultCount] = arr[i];
                resultCount++;
                System.out.println("Single Element is :"+arr[i]);
            }
        }

        System.out.println("Single Element are In the Arrays Is :");
        for (int i=0; i<resultCount; i++){
            System.out.print(result[i]);
        }

    }
}
