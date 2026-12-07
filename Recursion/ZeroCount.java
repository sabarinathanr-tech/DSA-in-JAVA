package Recursion;
import java.util.*;
public class ZeroCount {

    static int count(int n,int cnt){
        if(n==0){
            return cnt;
        }
        if((n%10)==0){
            return count(n/10,++cnt);
        }
        return count(n/10,cnt);
         
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(count(n,0));
    }
}
