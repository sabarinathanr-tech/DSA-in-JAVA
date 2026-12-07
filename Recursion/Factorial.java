package Recursion;

import java.util.*;
public class Factorial {

    //    Factorial of a number

    /* static int fact(int n){
        if(n==1){
            return 1;
        }
        return n*fact(n-1);
        
    } */

        // Sum of a digits of a number

/*     static int sum(int n){
        if(n>0 && n<=9){
            return n;
        }
        int rem=n%10;
   
        return sum(n/10)+rem; // return (n%10) + sum(n/10)
    } */

    //      Reverse a number 

/*     static int sum=0;

    static void rev1(int n){
        if(n==0){
            return;
        }
        sum=sum*10+(n%10);
        rev1(n/10);

    } */

    static int helper(int n){
        int digits=(int)(Math.log10(n))+1;

        return rev2(n,digits);
    }
    static int rev2(int n,int digits){
        if(n%10==n){
            return n;
        }
        int rem=(n%10);
        return rem*((int)Math.pow(10,digits-1)) + rev2(n/10,digits-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        //System.out.print(fact(n));
        //System.out.println(sum(n));
        // rev1(n);
        // System.out.println(sum);

        System.out.println(helper(n));
    }
}
