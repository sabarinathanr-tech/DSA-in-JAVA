package BitManipulation;
import java.util.*;
public class StringAtoZ {

    //  Find if a to z present in string using bitwise OR
    static String find(String s){

        int ans=0;
        
        for(int i=0;i<s.length();i++){
            int num=s.charAt(i)-'a';
            ans=ans|(1<<num);
        }
        return (ans==((1<<26)-1))?"yes":"no";
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String s=sc.next();
        System.out.print(find(s));
    }
}
