package OOPS;

import java.util.Scanner;
class SingleTone{

    private int num=0;
    SingleTone(){
        
    }

    private static SingleTone instance;

    public static SingleTone getInstance(){
        if(instance==null){
            instance=new SingleTone();
        }

        return instance;
    }
}
public class OneInstance {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        SingleTone obj=SingleTone.getInstance();
        
        
    }
}
