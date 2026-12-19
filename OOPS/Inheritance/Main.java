package OOPS.Inheritance;

import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
/*         Box box1=new Box();
        Box box2=new Box(1,2,3);

        Box box3=new Box(box1);

        box1.information();

        box1.display();

        box2.display(); */


        BoxWeight box4=new BoxWeight();

        BoxWeight box5=new BoxWeight();

        Box box6=new BoxWeight();

        System.out.println(box6.h)  ;

        //System.out.println(box4.weight+" "+box4.h);
        System.out.println(box5.weight);

    }
}
