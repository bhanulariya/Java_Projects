// inner - member, static, and Anonymous

class A2
{
    public void show()
    {
        System.out.println("in show");
    }
    class B2
    {
        public void display()
        {
            System.out.println("In Display");
        }

    }
    static class C2
    {
        public void display()
        {
            System.out.println("In Display-C");
        }

    }
}

public class InnerDemo {
    public static void main(String args[])
    {
        A2 obj = new A2();
        A2.B2 obj1 = obj.new B2();
        A2.C2 obj2 = new A2.C2();

        obj.show();
        obj1.display();
        obj2.display();
    }
}
