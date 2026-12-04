package Stacks;
import java.util.*;
public class Stacks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Stack<Integer> st=new Stack<>();

        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);
        System.out.println(st.pop());

       
    }
}
