package arrayQuestion;

import java.util.Scanner;

public class ContainMostWater {
    public  static  void main(String[] args) {

        Scanner sc  = new Scanner(System.in);

        int size;
        System.out.println("Enter the size of the arrays : ");
        size  = sc.nextInt();

        int [] arr = new int[size];

        System.out.println("Enter the Element of the arrays ");
        for(int i=0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }


        int start =0;
        int end = arr.length-1;

        int mostWater =0;

        while (start<end) {

            int width = end - start;
            int smallLength = 0;
            if (arr[start] < arr[end]) {
                smallLength = arr[start];
            } else {
                smallLength = arr[end];
            }

            int waterContains = width * smallLength;

            if (waterContains > mostWater) {
                mostWater = waterContains;
            }

            System.out.println("Water He Contains are :" + waterContains);

            if (arr[start] < arr[end]) {
                start++;
            } else {
                end--;
            }
        }


        System.out.println("The Most Water He Contains in the Arrays is :"+mostWater);
    }
}
