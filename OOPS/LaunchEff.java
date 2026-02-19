import java.util.*;

abstract class Shape{
    float area;

    abstract public void input();
    abstract public void compute();
    public void disp()
    {
        System.out.println("Area is "+area);
    }
}
class Rectangle1 extends Shape
{
    float length;
    float breath;
    

    public void input()
    {
        System.out.println("Calculation of Rectangle :");
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter length of rectangle :");
        length=scan.nextFloat();
        System.out.println("Please enter breath of rectangle :");
        breath=scan.nextFloat();
    }

    public void compute()
    {
        area=length*breath;
    }

    
}
class Square1 extends Shape
{
    float length;
    

    public void input()
    {
        System.out.println("Calculation of Square :");
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter Side of Square :");
        length=scan.nextFloat();
    }

    public void compute()
    {
        area=length*length;
    }

    
}
class Circle1 extends Shape
{
    float radius;
    

    public void input()
    {
        System.out.println("Calculation of Circle :");
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter radius of circle :");
        radius=scan.nextFloat();
    }

    public void compute()
    {
        area=radius*radius*3.14f;
    }

    
}
class Geometry
{
    public void poly(Shape ref)
    {
        ref.input();
        ref.compute();
        ref.disp();
    }
}

public class LaunchEff {
    public static void main(String args[])
    {

        Rectangle1 rec = new Rectangle1();
        Square1 sq = new Square1();
        Circle1 c = new Circle1();
        Geometry g = new Geometry();

        g.poly(rec);
        g.poly(sq);
        g.poly(c);

        
    }
}
