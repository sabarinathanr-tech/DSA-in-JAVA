package BitManipulation;

import java.util.Scanner;

public class NoOfDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=(int)(Math.log(n)/Math.log(2))+1;
        System.out.print(ans);
   
    }
}
