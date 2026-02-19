class Student3{
    private String name;
    private int age;

    public Student3(){
        this.name = "Bhanu";
        this.age = 21;
    }
    public Student3(String name){
        // super(); include automatically in all constructor it call to parent class constructor
        // this(); if you write this() method then constructor not include super() method
        this.name=name;
        this.age = 18;
    }
    public Student3(String name,int age){
        this.name=name;
        this.age=age;
    }
    public Student3(int age,String name){
        this.name=name;
        this.age=age;
    }

    public void disp(){
        System.out.println(name);
        System.out.println(age);
    }
}
public class Demo2 {
    public static void main(String[] args) {
        Student3 s1 = new Student3();
        Student3 s2 = new Student3("Rahul");
        Student3 s3 = new Student3("Satendra",20);
        Student3 s4 = new Student3(25,"Ram");

        s1.disp();
        s2.disp();
        s3.disp();
        s4.disp();
    }
}
