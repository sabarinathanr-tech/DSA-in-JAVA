package Recursion.Strings;
import java.util.*;
public class SubSets {

    // print all subset
    static List<List<Integer>> subSet(int[] arr){
        List<List<Integer>> outer=new ArrayList<>();

        outer.add(new ArrayList<>());


        for(int num:arr){
            int n=outer.size();
            for(int i=0;i<n;i++){
                List<Integer> internal=new ArrayList<>(outer.get(i));
                internal.add(num);

                outer.add(internal);
            }
        }

        return outer;
    }


    // Duplicate subset 

    static List<List<Integer>> subSetDup(int[] arr){
        Arrays.sort(arr);

        List<List<Integer>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());

        int start=0;
        int end=0;

        for(int i=0;i<arr.length;i++){
            start=0;
            if(i>0 && arr[i]==arr[i-1]){
                start=end+1;
            }

            end=outer.size()-1;
            int n=outer.size();

            for(int j=start;j<n;j++){
                List<Integer> internal=new ArrayList<>(outer.get(j));
                internal.add(arr[i]);

                outer.add(internal);
            }
        }

        return outer;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //  List<List<Integer>> list=subSet(arr);

        List<List<Integer>> list=subSetDup(arr);
        for(List<Integer> num:list ){
            System.out.println(num);
        }


    }
}
