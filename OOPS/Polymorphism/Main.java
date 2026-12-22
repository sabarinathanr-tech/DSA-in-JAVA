package OOPS.Polymorphism;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        // Triangle shape=new Shapes();

        Shapes shape=new Shapes();

        Square square=new Square();

        Circle circle=new Circle();

        circle.area();
    }
}
