import java.util.*;
public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long sum=0;
        long n=sc.nextLong();
        long total=n*(n+1)/2;
        n--;
        while(n!=0){
            sum=sum+(sc.nextInt());
            n--;
        }
        System.out.print(total-sum);
    }
}
