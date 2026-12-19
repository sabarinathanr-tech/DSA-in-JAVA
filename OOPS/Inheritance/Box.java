package OOPS.Inheritance;

public class Box {
    double l;
    double h;
    private double w;

    // If nothing passed in the constructor

    Box(){
        super();
        this.l=-1;
        this.h=-1;
        this.w=-1;
    }

    // cube

    Box(double side){
        this.l=side;
        this.h=side;
        this.w=side;
    }

    // three dif sides

    Box(double l,double h,double w){
        this.l=l;
        this.h=h;
        this.w=h;
    }

    // pass another object

    Box(Box obj){
        this.l=obj.l;
        this.h=obj.h;
        this.w=obj.w;
    }

    public void information(){
        System.out.println("Running the Box");
    }
    void display(){
        System.out.println(this.l+" "+this.h+" "+this.w);
    }
}
