package Array.SubArrays;

import java.util.*;

public class SubArray {


        //      print all subarrays

/*     static void printSubArray(int[] arr){

        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){

                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                }
                System.out.println();

            }
        }
    } */

    //  print all sub arraysum maxSum and MinSum

    /* static int maxSum(int[] arr){
        int max=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                max=Math.max(max,sum);
            }
        }
        return max;
    }

    static int minSum(int[] arr){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                min=Math.min(min,sum);
            }
        }
        return min;
    }

    static void subArraySum(int[] arr){

        System.out.println("All Sub Array Sum");

        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                System.out.print(sum+" ");
            }
        }   
        System.out.println();
        System.out.println("MinSum: "+minSum(arr));
        System.out.println("MaxSum: "+maxSum(arr));

    } */



    // print all sub array of given length

    static void fixedLength(int[] arr,int k){
        for(int i=0;i<=arr.length-k;i++){
            for(int j=i;j<i+k;j++){
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        //printSubArray(arr);
        //subArraySum(arr);
        int k=sc.nextInt();
        fixedLength(arr,k);

    }
}
