class Demoo1 // behind the scene it extends Object class
{
    void disp()
    {
        System.out.println("Demo 1 disp method called");
    }

}
class Demoo2 extends Demoo1
{
    
}
class Demoo3 extends Demoo2
{
    
}

public class MultiLevel {

    public static void main(String[] args) {
        Demoo3 d = new Demoo3();
        d.disp();
    }
    
}
