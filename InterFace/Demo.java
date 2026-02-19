@FunctionalInterface
interface A {

    void show();
    
}
@FunctionalInterface
interface X
{

    void abc();
}

class B implements A,X
{
    public void show()
    {
        System.out.println("in Show");
    }

    public void abc()
    {
        System.out.println("in abc");
    }

}

public class Demo
{
    public static void main(String args[])
    {
        B obj = new B();
        A obj1 = new B();

        obj.show();
        obj.abc();
        
        obj1.show();
        // obj1.abc(); bcoz A do not know about abc()
    
    }

}