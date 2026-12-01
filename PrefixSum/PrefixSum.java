package PrefixSum;
import java.util.*;
public class PrefixSum {

    static int[] prefix(int[] arr,int n){

        int[] prefix=new int[n];
        prefix[0]=arr[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        return prefix;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        
        System.err.println(Arrays.toString(prefix(arr,n)));

    }
}
