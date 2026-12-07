package Array.Sorting;


import java.util.Arrays;
import java.util.Scanner;

public class CyclicSort {

    static void swap(int[] arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }

    static void cycle(int[] arr){
        int i=0;
        while(i<arr.length){
            int crtIdx=arr[i]-1;
            if(arr[i]!=arr[crtIdx]){
                swap(arr,i,crtIdx);
            }else{
                i++;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        cycle(arr);
        System.out.print(Arrays.toString(arr));
    }
}
