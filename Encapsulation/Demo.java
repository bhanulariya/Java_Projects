class Student{
    private int age;
    private String name;

    

    public int getAge() {
        return age;
    }



    public void setAge(int age) {
        this.age = age;
    }



    public String getName() {
        return name;
    }



    public void setName(String name) {
        this.name = name;
    }



    public void show()
    {
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
    }
}

public class Demo{

    public static void main(String[] args) {
        
        Student s1 = new Student();
        Student s2 = new Student();
        //Setters
        s1.setName("Bhanu");
        s1.setAge(21);
        s2.setName("Rohit");
        s2.setAge(18);
        // Getters

        System.out.println(s1.getName());
        System.out.println(s1.getAge());
        System.out.println(s2.getName());
        System.out.println(s2.getAge());

    }
}