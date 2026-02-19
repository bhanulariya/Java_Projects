class Animal // behind the scene it extends Object class
{

    void sleep()
    {
        System.out.println("Animal needs sleep");
    }

}
class Tiger extends Animal
{

}
public class SingleInherit {
 
    public static void main(String []args)
    {
        Tiger t = new Tiger();
        t.sleep();
    }
}
