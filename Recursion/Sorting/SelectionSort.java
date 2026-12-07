package Recursion.Sorting;
import java.util.*;
public class SelectionSort {
    static void swap(int[] arr,int a,int b){
        int t=arr[a];
        arr[a]=arr[b];
        arr[b]=t;
    }   


    
    static void selection(int[] arr,int r,int c,int max){
        if(r==0){
            return;
        }
        if(c<r){
            if(arr[c]>arr[max]){
                selection(arr,r,++c,c);
            }else{
                selection(arr,r,++c,max);
            }
        }else{
            swap(arr,max,r-1);
            selection(arr,r-1,0,0);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        selection(arr,arr.length,0,0);
        System.out.println(Arrays.toString(arr));
    }
}
