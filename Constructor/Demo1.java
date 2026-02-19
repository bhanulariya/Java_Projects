class Student1{
    private String name;
    private int age;

    // Student1(){
          //  this is not generate automatic because you create a construsctor
    // }
    Student1(String name,int age)
    {
        this.name=name;
        this.age=age;
    }

    public String getName()
    {
        return name;
    }

    public int getAge(){
        return age;
    }
}
public class Demo1 {
    public static void main(String[]args)
    {
        Student1 s1 = new Student1("Bhanu", 21);
        // Student1 s1 = new Student1(); it throws error because you created constructor in class, default const. not generate
        String name = s1.getName();
        int age = s1.getAge();
        System.out.println(name);
        System.out.println(age);
    }
}
