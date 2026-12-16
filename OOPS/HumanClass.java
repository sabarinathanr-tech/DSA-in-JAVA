package OOPS;
import java.util.*;

class Human{
    String name;
    int age;
    int salary;
    char gender;
    boolean married;

    final int aadhaarId;

    final boolean isLivingBeing=true;

    static long totalSalary;

    static long population;

    static void message(){
        System.out.println("This is an message");
    }

    void display(){
        System.out.println("Name: "+this.name);
        System.out.println("Age: "+this.age);
        System.out.println("Salary: "+this.salary);
        System.out.println("Gender: "+this.gender);
        System.out.println("Married: "+this.married);
        System.out.println("Aadhaar ID: "+this.aadhaarId);
        System.out.println("total population: "+Human.population);
        System.out.println("Total salary of all human: "+Human.totalSalary);
        System.out.println("is this a living being: "+this.isLivingBeing);

    }

    Human(String name,int age,int salary,char gender,boolean married,int aadhaarId){
        this.name=name; 
        this.age=age;
        this.salary=salary;
        this.gender=gender;
        this.married=married;
        this.aadhaarId=aadhaarId;



        totalSalary+=salary;
        population+=1;
    }
}



public class HumanClass {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int a=10;

        Human mohit=new Human("Mohit",18,1000,'m',true,908978);

        Human ragunath=new Human("Ragunath",19,1000,'m',true,907899);

        Human sabari=new Human("Sabari",18,1000,'m',false,788978);

        Human.message();

        System.out.println("Is this Human a living Being "+ragunath.isLivingBeing);

        //     static example

        sayHello();
        HumanClass obj=new HumanClass();
        obj.welcome();

    }

    static void sayHello(){
        System.out.println("Hello!");
    }

    void welcome(){
        System.out.println("Welcome!");
    }
}