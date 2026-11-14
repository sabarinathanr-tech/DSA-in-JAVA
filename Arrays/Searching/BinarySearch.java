import java.util.Scanner;

public class BinarySearch{

        //       Binary search

    static int binarySearch(int[] arr,int target,int start,int end){

        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }

        return -1;
    }


        //      OrderAgnosticBS

/*     static int OrderAgnosticBS(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        if(arr.length==0){
            return -1;
        }
        boolean isAsc=arr[start]<arr[end];
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(isAsc==true){
                if(arr[mid]<target){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
            else{
                if(arr[mid]<target){
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }
        }
        return -1;
    } */

        
        //      ceiling of a number 

    
/*  static int ceilingBS(int[] arr,int target){
        if(arr.length==0)   return -1;

        int start=0;
        int end=arr.length-1;
        int potential=0;
        while(start<=end){
            int mid=start + (end-start)/2;
            if(arr[mid]==target){
                return arr[mid];
            }
            else if(arr[mid]>target){
                potential=arr[mid];
                end=mid-1;
                
            }
            else{
                start=mid+1;
            }
        }
        return potential;
       
    } */

                    //  or

/*     static int ceilingBS(int[] arr,int target){
        if(arr.length==0)   return -1;

        int start=0;
        int end=arr.length-1;

        while(start<=end){
            int mid=start + (end-start)/2;

            if(arr[mid]==target){
                return arr[mid];
            }
            else if(arr[mid]>target){

                end=mid-1;
                
            }
            else{
                start=mid+1;
            }
            
        }
        return arr[start];  //same for floor too, arr[end] 

       
    } */
    
        //      Infinite Array Binary Search  or Exponential search 

    static int infiniteArray(int[] arr,int target){
        int start=0;
        int end=1;

        while(arr[end]<target){
            int temp=end+1;
            end=end+((end-start)+1)*2;      //  or   end=end+(end-(start-1))*2;
            start=temp;
        }

        return binarySearch(arr, target, start, end);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int target=sc.nextInt();
        //int start=0,end=arr.length;

        // System.out.print(binarySearch(arr,target,start,end));
        //System.out.println(OrderAgnosticBS(arr,target));
        //System.out.println(ceilingBS(arr,target));
        System.out.println(infiniteArray(arr,target));
        
    }
}