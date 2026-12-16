package Patterns;

import java.util.*;

public class AllPatterns {

    public static void packagePattern(int n){
            
            /* 

            *
            **
            ***
            ****
            ****
            ***
            **
            *
            
            */

            for(int i=1;i<=(2*(n-1));i++){
                int c=(i<n)?i:(2*n)-i-1;
                for(int j=1;j<=c;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=5;

        /*

        *
        **
        ***
        ****
        *****
        
        */

    /*for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            System.out.print("*");
        }
        System.out.println();
    } */


        /* 
        *****
        *****
        *****
        *****
        *****
        */

/*         for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        } */

        /* 

        *****
        ****
        ***
        **
        * 

        */

/*         for(int i=1;i<=n;i++){
            for(int j=n;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        } */


            /* 

            * 
            * * 
            * * * 
            * * * * 
            * * * * * 
            * * * * 
            * * * 
            * * 
            * 
                
                */
            
/*             for(int i=1;i<=(2*n-1);i++){
                int c=(i<=n)?i:(2*n)-i;
                
                int s=n-c;

                for(int k=1;k<=s;k++){
                    System.out.print(" ");
                }

                for(int j=1;j<=c;j++){
                    System.out.print("* ");
                }
                System.out.println();
            } */

            /*    
                1
               212
              32123
             4321234
            543212345

            */

/*             for(int i=1;i<=n;i++){

                for(int k=1;k<=n-i;k++){
                    System.out.print(" ");
                }
                for(int j=i;j>=1;j--){
                    System.out.print(j);
                }
                for(int l=2;l<=i;l++){
                    System.out.print(l);
                }
                System.out.println();
            } */

            /*                 
             1
            212
           32123
          4321234
         543212345
          4321234
           32123
            212
             1
 */
            /* for(int i=1;i<=(2*n-1);i++){

                int c=(i<n)?i:(2*n)-i;

                int s=n-c;
                for(int k=1;k<=s;k++){
                    System.out.print(" ");
                }
                for(int j=c;j>=1;j--){
                    System.out.print(j);
                }
                for(int j=2;j<=c;j++){
                    System.out.print(j);
                }

                
                System.out.println();
            } */


                /* 
                0 0 0 0 0 0 0 0 
                0 1 1 1 1 1 1 0 
                0 1 2 2 2 2 1 0 
                0 1 2 3 3 2 1 0 
                0 1 2 3 3 2 1 0 
                0 1 2 2 2 2 1 0 
                0 1 1 1 1 1 1 0 
                0 0 0 0 0 0 0 0  */

            /* int t=2*n-1;
            for(int i=1;i<(t);i++){
                for(int j=1;j<(t);j++){
                    int row=Math.min(Math.min(i-1,j-1),Math.min(t-i-1,t-j-1));
                    System.out.print(row+" ");
                }
                System.out.println();
            } */

            /* 
            5 5 5 5 5 5 5 5 5 
            5 4 4 4 4 4 4 4 5 
            5 4 3 3 3 3 3 4 5 
            5 4 3 2 2 2 3 4 5 
            5 4 3 2 1 2 3 4 5 
            5 4 3 2 2 2 3 4 5 
            5 4 3 3 3 3 3 4 5 
            5 4 4 4 4 4 4 4 5 
            5 5 5 5 5 5 5 5 5  
            */               

            /* int t=2*n;
            for(int i=1;i<(t);i++){
                for(int j=1;j<(t);j++){
                    int row=n-Math.min(Math.min(i-1,j-1),Math.min(t-i-1,t-j-1));
                    System.out.print(row+" ");
                }
                System.out.println();
            } */

        /*    
                 
        *                 * 
        * *             * * 
        *   *         *   * 
        *     *     *     * 
        *       * *       * 
        *       * *       * 
        *     *     *     * 
        *   *         *   * 
        * *             * * 
        *                 * 
 */

        for(int i=1; i<=2*n; i++){
            int c = (i<=n) ? i : (2*n-i+1);

            for(int j=1; j<=2*n; j++){
                if(j==1 || j==2*n || j==c || j==(2*n-c+1)){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }

            System.out.println();
        }


            
    }
}
