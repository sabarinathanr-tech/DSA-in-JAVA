package Recursion.Strings;
import java.util.*;
public class Permutation {
        // print all subset and permutations
    static void subSet(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch=up.charAt(0);

        for(int i=0;i<=p.length();i++){

            String f=p.substring(0,i);
            String s=p.substring(i,p.length());

            subSet(f+ch+s,up.substring(1));
        }
    }

    static ArrayList<String> subSet1(String p,String up){
        if(up.isEmpty()){
           ArrayList<String> list=new ArrayList<>();
           list.add(p);
           return list;
        }

        char ch=up.charAt(0);
        ArrayList<String> ans=new ArrayList<>();

        for(int i=0;i<=p.length();i++){

            String f=p.substring(0,i);
            String s=p.substring(i,p.length());

            ans.addAll(subSet1(f+ch+s,up.substring(1)));
        }

        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();

        subSet("",s);
        System.out.println(subSet1("", s));

    }
}
