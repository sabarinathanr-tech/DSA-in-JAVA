package OOPS;

import java.util.*;
import Patterns.*;

public class Packages {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Intro.greet();
        AllPatterns.packagePattern(5);
        Human sabari = new Human("sabari", 18, 1000,'m', false,908987);
        sabari.display();

    }
}
