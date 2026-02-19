class Demoo1
{
    int a,b;

    Demoo1()
    {
        //super();
        System.out.println("Parent class Constructor");
    }
    Demoo1(int x,int y)
    {
        this();
        System.out.println("Parameterized parent class constructor");
        a=x;
        b=y;
    } 

}
class Demoo2 extends Demoo1
{
   int m,n;

    Demoo2()
    {
        this(10,20);
        System.out.println("Child class Constructor");
    }
    Demoo2(int x,int y)
    {
        super(10,20);
        System.out.println("Parameterized child class constructor");
        m=x;
        n=y;
    } 

}
public class Demo3
{
    public static void main(String []args)
    {
        Demoo2 d = new Demoo2();
    }
}