package OOPS;
import java.util.*;

class Student{
    int rno;
    String name;
    int marks;


    void greeting(){
        System.out.println("Our course welcomes "+this.name);
    }

    void display(){
        System.out.println(this.rno);
        System.out.println(this.name);
        System.out.println(this.marks);
    }

    Student(){
        this.rno=3;
        this.name="ragunath";
        this.marks=100;
    }
    Student(int rno,String name,int marks){
        this.rno=rno;
        this.name=name;
        this.marks=marks;
    }

    Student(Student object){
        this.rno=object.rno;
        this.name=object.name;
        this.marks=object.marks;
    }
}

public class Intro {

    public static void greet(){
        System.out.println("This is Sabari. Welcome!");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


        //int a=10;

        // int[] rno=new int[5];  // {1,2,3,4,5};

        // String[] names=new String[5];  // {kunal,sabari,ragunath,mohit,rugenthra}

        Student student1=new Student();

        student1.rno=1;
        student1.name="kunal";
        student1.marks=99;


        Student student2=new Student();

        student2.rno=2;
        student2.name="sabari";
        student2.marks=98;

        Student student3=new Student();

        Student student4=new Student(4,"rugenthra",88);

        student3.greeting();



        Student one=new Student(5,"mohit",99);

        Student two=new Student(one);

        two.display();


    }
}
