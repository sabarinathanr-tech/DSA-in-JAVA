package Recursion;
import java.util.*;


public class Fibonacci {
    static int fibonacci(int n){
        if(n<2){
            return n;
        }
        
        return fibonacci(n-1) + fibonacci(n-2);
    }
    public static void main(String[] arinarySegs) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print(fibonacci(n));
    }
    
}
