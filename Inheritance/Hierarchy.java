class Animal1 // behind the scene it extends Object class
{

    void sleepp()
    {
        System.out.println("Sleeping");
    }

}
class Dog extends Animal1
{

}
class Lion extends Animal1
{
    
}
class Cow extends Animal1
{
    
}
public class Hierarchy {

    public static void main(String []args)
    {
        Dog d = new Dog();
        Lion l = new Lion();
        Cow c = new Cow();

        d.sleepp();
        l.sleepp();
        c.sleepp();
    }
    
}
