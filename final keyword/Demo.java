
// final class Animal
// {
//     void sleep()
//     {
//         System.out.println("Animal is sleeping");
//     }

// } If we make a class final so we cant inherit the class

class Animal
{
    final int age = 19 ;

    final void sleep() // we can not override the final method
    {
        System.out.println("Animal is sleeping");
        // age = 20;  we cant modify the final variable
    }

}
class Tiger extends Animal
{

}
class Demo
{
    public static void main(String args[])
    {
        Tiger t = new Tiger();
        t.sleep();
    }
}