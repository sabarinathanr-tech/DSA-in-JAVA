package Array.SubArrays;
import java.util.*;
public class SubMatrices {

    //  print all sub Matrices 
    static void printSubMatrices(int[][] matrix){
        int n=matrix.length;
        int m=matrix[0].length;

        for(int r1=0;r1<n;r1++){
            for(int r2=r1;r2<n;r2++){
                for(int c1=0;c1<m;c1++){
                    for(int c2=c1;c2<m;c2++){

                        for(int i=r1;i<=r2;i++){
                            for(int j=c1;j<=c2;j++){
                                System.out.print(matrix[i][j]+" ");
                            }
                            System.out.println();
                        }


                    }
                }
            }
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int m=sc.nextInt();

        int[][] matrix=new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j]=sc.nextInt();
            }
        }

        printSubMatrices(matrix);
        sc.close();
    }
}
