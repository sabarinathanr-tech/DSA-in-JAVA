package BitManipulation;
import java.util.*;
public class MagicNo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        int n=sc.nextInt();
        for (int i = 1; i <= 32; i++) {
            if ((n & 1) == 1) {
                sum += (int) Math.pow(5, i);
            }
            n >>= 1;
        }
        System.out.print(sum);
    }
}
