package Numbers;
import java.util.*;
public class GcdLcm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();

        int lcm=a*b;

        while(b!=0){
            int t=b;
            b=a%b;
            a=t;
        }

        int gcd=a;
        lcm=lcm/gcd;

        System.out.println("GCD: "+gcd);
        System.out.println("LCM: "+lcm);

    }
}
