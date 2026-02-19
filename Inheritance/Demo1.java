class Human1 // behind the scene it extends Object class
{
    private String name;
    int age;

    Human1()
    {
        System.out.println("Human 1 Constructor");
    }

    void sleep()
    {
        age=18;
        System.out.println("Humans need good sleep");
        System.out.println(age);
    }

}
class Student1 extends Human1
{
    // Student1()
    // {
    //     super(); and the constructor also not inherit 
    // }

    void disp()
    {
        System.out.println("The age is "+age);
        // System.out.println(name); because name is private so it is not inherit
    }

}
public class Demo1 {

    public static void main(String []args)
    {

        Student1 st = new Student1();
        st.sleep();
        st.disp();

    }
    
}
