package arrayQuestion;

import java.util.Scanner;

public class ContainMostWater {
    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int size;
        System.out.println("Enter the size of the arrays: ");
        size = sc.nextInt();

        int arr[] = new int[size];
        System.out.println("Enter the Element of the arrays: ");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }


        System.out.println("Contains Most Waters: ");

        int start = 0;
        int end = arr.length - 1;

        int mostContainWater = 0;

        while (start<end) {

            int width = end - start;
            int minLength = 0;

            if (arr[start] < arr[end]) {
                minLength = arr[start];
            } else {
                minLength = arr[end];
            }

            int containWater = width * minLength;
            System.out.println("Water Contains is : "+containWater);

            if(containWater>mostContainWater) {
                mostContainWater = containWater;
            }


            if(arr[start]<arr[end]){
                start++;
            }else{
                end--;
            }
        }

        System.out.println("Water Contains are  :"+mostContainWater+"In The Arrays ");
    }
}