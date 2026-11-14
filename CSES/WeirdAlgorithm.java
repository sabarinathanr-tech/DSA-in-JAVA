import java.util.*;

public class WeirdAlgorithm{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        System.out.print(n+" ");
        while(true){
            if(n==1){
                break;
            }
            if(n%2==0){
                System.out.print(n/2+" ");
                n=n/2;
            }
            else{
                System.out.print(n*3+1+" ");
                n=n*3+1;
            }
        }
    }
}