class Student{
    private String name;
    private int age;

    Student(String name,int age)
    {
        this.name=name;
        this.age=age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
public class Demo{
    public static void main(String []args)
    {
        Student s1 = new Student("Rahul",18);


        String name = s1.getName();
        int age = s1.getAge();

        System.out.println(name);
        System.out.println(age);

    }
}