package Array.Sorting;
import java.util.*;;
public class MergeSort {

    static void sort(int[] arr,int start,int end){
        if(start>=end){
            return;
        }


        int mid=(start+end)/2;

        sort(arr,start,mid);
        sort(arr,mid+1,end);

        merge(arr,start,mid,end);

    }

    static void merge(int[] arr,int start,,int mid,int end){
        int[] mix=new int[end-start];

        int i=start;
        int j=mid;
        int k=0;

        while(i<mid && j<second.length){
            if(first[i]<second[j]){
                mix[k]=first[i];
                i++;
            }else{
                mix[k]=second[j];
                j++;
            }
            k++;
        }

        while(i<first.length){
            mix[k]=first[i];
            i++;
            k++;
        }
        while(j<end){
            mix[k]=second[j];
            j++;
            k++;
        }

        return mix;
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
