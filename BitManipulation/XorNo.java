package BitManipulation;
import java.util.*;
public class XorNo {

    // Find xor of all no from 0 to a

    static int findXor(int a){
    
        if(a%4==0){
            return a;
        }else if(a%4==1){
            return 1;
        }else if(a%4==2){
            return a+1;
        }else if(a%4==3){
            return 0;
        }
        return -1;
        
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int a=sc.nextInt();
        int b=sc.nextInt();

        int ans=findXor(a-1)^findXor(b);
        
        System.out.println(ans);
     
        
    }
}
