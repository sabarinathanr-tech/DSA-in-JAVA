package OOPS.Inheritance;

public class BoxWeight extends Box {
    double weight;

    BoxWeight(){
        this.weight=-1;
    }

    BoxWeight(double l,double h, double w, double weight){
        super(l,h,w);   // declared by default

        this.weight=weight;

        // super(l,h,w); // Parent dont care child but child do care about parent
    }
}
