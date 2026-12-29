package arrayQuestion;

import java.util.Scanner;

public class BuySellStockON2 {
    public static void main(String[] args) {

        System.out.println("Buy and Sell Stock");

        Scanner sc = new  Scanner(System.in);

        int size;
        System.out.println("Enter the size of the arrays: ");
        size = sc.nextInt();

        int arr[] = new int[size];
        System.out.println("Enter the Element of the arrays: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Arrays are ");

        System.out.println("Logics With Nested Loops ");

        int maxProfit=0;

        for(int i=0; i<arr.length; i++){
            int profit =0;
            int secondIndex = -1;
            for(int j=i+1; j<arr.length; j++){
                 profit = arr[j]-arr[i];
                 secondIndex = arr[j]; // second index contains the index of the maxi
            }

            if(profit>maxProfit){
                maxProfit = profit;
            }

            System.out.println("CurrentPrice is : "+secondIndex + " Minimum Stock Price is : "+ arr[i] + " And  Profit is : "+ profit);
        }

        System.out.println("Maximum Profit  is : "+ maxProfit);
    }
}
