import java.util.*;

public class Set {
    static boolean containsDup(int[] arr,int k){
        HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                return true;
            }
            set.add(arr[i]);
            
            if(set.size()>k){
                set.remove(arr[i-k]);
            }
        }

        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        System.out.println(containsDup(arr,k));
    }
}
