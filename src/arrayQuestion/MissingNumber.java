package arrayQuestion;

import java.util.Scanner;

public class MissingNumber {
    // Missing Number in the arrays
    public  static  void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size;
        System.out.println("Enter the size of the array");
        size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter the Element of the Array ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        //  Step of missing Number
        // 1. Array sum

        int arraySum = 0;
        for(int i=0; i<arr.length; i++){
            arraySum+= arr[i];
        }
        System.out.println("Array Sum is :"+arraySum);

        // 2. Length +1 and Calculate Mathematical Calculations
        int length = arr.length+1;
        int actualSum = length * (length+1)/2;

        System.out.println("Actual Sum :"+actualSum);

        int missingNumber = actualSum-arraySum;
        System.out.println("Missing Number is :"+ missingNumber);
    }
}
