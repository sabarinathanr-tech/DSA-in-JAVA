package Recursion;
import java.util.*;
public class Palindrome {

    // brute Palindrome or not  

     static int helper(int n){
        if(n==0){
            return 0;
        }
        int digits=(int)(Math.log10(n))+1;
        return rev(n,digits);
    }
    static int rev(int n,int digits){
        if(n%10==n){
            return n;
        }
        return (n%10)*((int)Math.pow(10,digits-1)) + rev(n/10,digits-1);
    }

    static boolean isPalin(int n,int rev){
        return n==rev;
    } 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
    
        System.out.println(n >= 0 && isPalin(n,helper(n)));
    }
}
