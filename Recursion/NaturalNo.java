package Recursion;
import java.util.*;
public class NaturalNo {

    static void func(int n){

        if(n==1){
            System.out.print(1);
            return;
        }
        System.out.print(n+" ");
        func(n-1);
    }

    //  Head recursion
    static void funcRev(int n){
        if(n!=1){
            funcRev(n-1);
        }
        System.out.print(n+" ");
        
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        funcRev(n);
        System.out.println();
        func(n);
    }
}
