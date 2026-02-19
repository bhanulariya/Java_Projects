class Demo
{
    static void dis1()
    {
        System.out.println("Static method display 1");
    }

    void dis2(){
        System.out.println("Non Static method dis2");
    }
}


public class Static1 {

    public static void main(String[]args)
    {
        Demo.dis1();
        // Demo.dis2();  it not allowed only for static method

        Demo d = new Demo();

        d.dis1(); // it invoke with object reference and without object reference
        d.dis2();
    }
    
}
