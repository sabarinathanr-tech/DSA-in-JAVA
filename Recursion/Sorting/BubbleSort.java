package Recursion.Sorting;
import java.util.*;
public class BubbleSort {

    static void swap(int[] arr,int a,int b){
        int t=arr[a];
        arr[a]=arr[b];
        arr[b]=t;
    }

    static void sort(int[] arr,int r,int c){
        if(r==0){
            return;
        }
        if(c<r){
            if(arr[r]<arr[c]){
                swap(arr,r,c);
            }
            sort(arr,r,c+1);
        }else{
            sort(arr,r-1,0);
        }
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        sort(arr,arr.length-1,0);

        System.out.println(Arrays.toString(arr));
    }
}
