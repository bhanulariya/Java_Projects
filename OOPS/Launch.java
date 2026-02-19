import java.util.*;

class Rectangle{
    float length;
    float breath;
    float area;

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

    public void disp()
    {
        System.out.println("The Area of Rectangle is "+area);
    }
}
class Square{
    float length;
    float area;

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

    public void disp()
    {
        System.out.println("The Area of Square is "+area);
    }
}
class Circle{
    float radius;
    float area;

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

    public void disp()
    {
        System.out.println("The Area of Circle is "+area);
    }
}

public class Launch {

    public static void main(String args[])
    {
        Rectangle rec = new Rectangle();
        rec.input();
        rec.compute();
        rec.disp();
        Square sq = new Square();
        sq.input();
        sq.compute();
        sq.disp();
        Circle c = new Circle();
        c.input();
        c.compute();
        c.disp();
    }
    
}
