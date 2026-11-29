package Recursion;
import java.util.*;

public class BinarySearch {
    static int search(int[] arr,int target,int start,int end){
        if(start>end){
            return -1;
        }
        int mid=start+(end-start)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(arr[mid]<target){
            return search(arr,target,mid+1,end);
        }
        return search(arr,target,start,mid-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={1,2,4,5,6,8,56,78,89};
        int target=4;
        System.out.print(search(arr,target,0,arr.length-1));
    }
}
