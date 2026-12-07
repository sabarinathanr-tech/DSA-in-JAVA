package Array.Searching;
import java.util.*;
public class Linearsearch {

    // static int linearSearch(int[] arr,int target,int n){
    //     for(int i=0;i<n;i++){
    //         if(arr[i]==target){
    //             return i;
    //         }
    //     }
    //     return -1;
    // }
    // public static void main(String[] args) {
    //     Scanner  sc=new Scanner(System.in);
    //     int n=sc.nextInt();
    //     int[] arr=new int[n];
    //     for(int i=0;i<n;i++){
    //         arr[i]=sc.nextInt();
    //     }
    //     int target=sc.nextInt();
        
    //     System.out.print("The element "+target+" found at Index: "+linearSearch(arr, target,n));
    // }


    static boolean searchChar1(String name,char target){
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)==target){
                return true;
            }
        }
        return false;
    }

    static boolean searchChar2(String name,char target){
        for(char ch:name.toCharArray()){
            if(ch==target){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String name=sc.next();
        char target=sc.next().charAt(0);
        System.out.println(searchChar1(name,target));
        System.out.println(searchChar2(name,target));

    }
}
