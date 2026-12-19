package OOPS;

import java.util.*;

public class StaticBlock {

    static int a=4;
    static int b;

    static{             // ran once
        System.out.println("The class is loaded");
        b=a*5;
    }   

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        StaticBlock obj=new StaticBlock();
        System.out.println(StaticBlock.a+" "+StaticBlock.b);

        StaticBlock obj1=new StaticBlock();

        StaticBlock.b+=5;
        System.out.println(StaticBlock.a+" "+StaticBlock.b);


    }
}
