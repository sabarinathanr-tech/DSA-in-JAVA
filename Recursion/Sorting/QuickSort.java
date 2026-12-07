package Recursion.Sorting;


import java.util.Arrays;
import java.util.Scanner;

public class QuickSort {
    static void sort(int[] arr,int low,int high){
        int s=low;
        int e=high;
        if(low>=high){
            return;
        }
        int mid=low=(high-low)/2;

        int pivot=arr[mid];
        while(low<=high){
            while(arr[low]<pivot){
                low++;
            }
            while(arr[high]>pivot){
                high--;
            }

            if(low<=high){
                int t=arr[low];
                arr[low]=arr[high];
                arr[high]=t;
            }
        }
        sort(arr,s,e);
        sort(arr,low,high);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        sort(arr,0,arr.length-1);

        System.out.println(Arrays.toString(arr));
    }
}
