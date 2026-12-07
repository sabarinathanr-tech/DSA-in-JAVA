package Recursion.Patterns;
import java.util.*;
public class pattern {


    /* 

    * * * * * 
    * * * * 
    * * * 
    * * 
    * 
    
    */
    static void pattern1(int r,int c){
        if(r==0){
            return;
        }
        if(c<=r){
            System.out.print("* ");
            pattern1(r,c+1);
        }else{
            System.out.println();
            pattern1(r-1, 1);
        }

    }

    /* 

    * 
    * * 
    * * * 
    * * * * 
    * * * * * 

    */
    static void pattern2(int r,int c){
        if(r==0){
            return;
        }
        if(c<=r){
            pattern2(r,c+1);
            System.out.print("* ");
        }else{
            pattern2(r-1, 1);
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        pattern1(n,1);
        pattern2(n,1);
    }
}
