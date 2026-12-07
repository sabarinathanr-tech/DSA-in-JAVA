package Array.Searching;
import java.util.Scanner;
import java.util.Arrays;

public class BinarySearch{

        //       Binary search

/*     static int binarySearch(int[] arr,int target,int start,int end){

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
 */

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

/*     static int infiniteArray(int[] arr,int target){
        int start=0;
        int end=1;

        while(arr[end]<target){
            int temp=end+1;
            end=end+((end-start)+1)*2;      //  or   end=end+(end-(start-1))*2;
            start=temp;
        }

        //return binarySearch(arr, target, start, end);
        return Arrays.binarySearch(arr,start,end+1,target);
    } */


/*     static int[] searchRowColWise2D(int[][] matrix,int target){
        int r=0;
        int c=matrix[0].length-1;
        while(r<matrix.length && c>=0){
            if(matrix[r][c]==target){
                return new int[]{r,c};
            }
            else if(matrix[r][c]<target){
                r++;
            }else{
                c--;
            }
        }   
        return new int[]{-1,-1};
    } */

        //Binary Search 2D matrix
    static int[] binarySearch2D(int[][] matrix,int row,int cStart,int cEnd,int target){
        while(cStart<=cEnd){
            int mid=cStart+(c   End-cStart)/2;
            if(matrix[row][mid]==target){
                return new int[]{row,mid};
            }else if(matrix[row][mid]<target){
                cStart=mid+1;
            }else{
                cEnd=mid-1;
            }
        }
        return new int[]{-1,-1};
    }
        //  sorted 2d matrix Search
    static int[] search2DMatrix(int[][] matrix,int target){
        int rows=matrix.length;
        int cols=matrix[0].length;
        if(rows==1){
            return binarySearch2D(matrix,0,0,cols-1,target);
        }
        int rStart=0;
        int rEnd=rows-1;
        int cMid=cols/2;

        while(rStart<(rEnd-1)){
            int mid=rStart+(rEnd-rStart)/2;
            if(matrix[mid][cMid]==target){
                return new int[]{cMid,mid};
            }else if(matrix[mid][cMid]<target){
                rStart=mid;
            }else{
                rEnd=mid;
            }
        }
        if(matrix[rStart][cMid]==target){
            return new int[]{rStart,cMid};
        }
        if(matrix[rStart+1][cMid]==target){
            return new int[]{rStart+1,cMid};
        }
        
        // before col mid 1
        if(target<=matrix[rStart][cMid-1]){
            return binarySearch2D(matrix, rStart, 0, cMid-1, target);
        } 
        // before col mid 1
        if(target>=matrix[rStart][cMid+1] && target<=matrix[rStart][cols-1]){
            return binarySearch2D(matrix, rStart, cMid+1,cols-1, target);
        }
        // before col mid 2
        if(target<=matrix[rStart+1][cMid-1]){
            return binarySearch2D(matrix, rStart+1, 0, cMid-1, target);
        }
        // before col mid 2
        else{
            return binarySearch2D(matrix, rStart+1, cMid+1, cols-1, target);
        }
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //int n=sc.nextInt();

        int r=sc.nextInt();
        int c=sc.nextInt();
        int[][] matrix=new int[r][c]; //2D

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j]=sc.nextInt();
            }
        }

        /* int[] arr=new int[n];    // 1D
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } */

        int target=sc.nextInt();

        //System.out.println(Arrays.toString(searchRowColWise2D(matrix, target)));
        System.out.println(Arrays.toString(search2DMatrix(matrix,target)));
        
        //int start=0,end=arr.length;

        // System.out.print(binarySearch(arr,target,start,end));
        //System.out.println(OrderAgnosticBS(arr,target));
        //System.out.println(ceilingBS(arr,target));
        // System.out.println(infiniteArray(arr,target));
        
    }
}