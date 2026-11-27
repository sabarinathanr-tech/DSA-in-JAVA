package Patterns;

import java.util.*;

public class AllPatterns {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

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
            **
            ***
            ****
            ****
            ***
            **
            *
            
            */

            /* for(int i=1;i<=(2*(n-1));i++){
                int c=(i<n)?i:(2*n)-i-1;
                for(int j=1;j<=c;j++){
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

            
    }
}
