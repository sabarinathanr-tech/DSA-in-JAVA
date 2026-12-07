package Recursion;
import java.util.*;
public class LinearSearch {

    // Find all occurence of target

/*     static ArrayList<Integer> list=new ArrayList<>();

    static void findAllIndex(int[] arr,int target,int index){
        if(index==arr.length){
            return;
        }
        if(arr[index]==target){
            list.add(index);
        }

        findAllIndex(arr, target, ++index);
    } */

    //   is target exists
    static boolean linear(int[] arr,int target,int index){
        if(index==arr.length){
            return false;
        }
        return arr[index]==target || linear(arr,target,++index);
    }

    static ArrayList<Integer> find(int[] arr,ArrayList<Integer> list,int target,int index){
        if(index==arr.length){
            return list;
        }

        if(arr[index]==target){
            list.add(index);
        }
        return find(arr,list,target,++index);
    }

    static ArrayList<Integer> find2(int[] arr,int target,int index){

        ArrayList<Integer> list=new ArrayList<>();

        if(index==arr.length){
            return list;
        }

        if(arr[index]==target){
            list.add(index);
        }

        ArrayList<Integer> newAns= find2(arr,target,++index);
        list.addAll(newAns);
        return list;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();

        System.out.println(linear(arr,target,0));
        //findAllIndex(arr,target,0);

        //System.out.println(list.toString());

        System.out.println(find(arr,new ArrayList<>(),target,0));
        System.out.println(find2(arr,target,0));
    }
}
