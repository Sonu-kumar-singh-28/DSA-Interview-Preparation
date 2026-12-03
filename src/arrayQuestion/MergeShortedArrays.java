package arrayQuestion;

import java.util.Scanner;

public class MergeShortedArrays{
    public  static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int size1;
        int size2;

        System.out.println("Enter the First Size of Arrays: ");
        size1 = sc.nextInt();

        System.out.println("Enter The second Size of the Arrays: ");
        size2 = sc.nextInt();

        int[] arr1 = new int[size1];
        int [] arr2 = new int[size2];

        System.out.println("Enter the Element Of the First Arrays");
        for(int i=0; i<arr1.length; i++){
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter the Element Of the Second Arrays");
        for(int i=0; i<arr2.length; i++){
            arr2[i] = sc.nextInt();
        }


        // Actual Merge Arrays
        int i=0;
        int j= 0;
        int k =0;

        int[] result =  new int[arr1.length+ arr2.length];

        while (i<arr1.length && j<arr2.length){
            if(arr1[i] <arr2[j]){
                result[k] = arr1[i];
                i++;
                k++;
            }else{
                result[k] = arr2[j];
                k++;
                j++;
            }
        }
        while (i<arr1.length){
            result[k] = arr1[i];
            i++;
            k++;
        }
        while (j<arr2.length){
            result[k] = arr2[j];
            j++;
            k++;
        }

        System.out.println("print the Merge Both  Arrays");

        for (int l=0; l<k;  l++){
            System.out.print(result[l]+" ");
        }

    }
}
