class Demo2
{
    static int a;
    static int b;

    int n;
    int m;

    static{
        a = 10;
        b = 20;
        System.out.println("Static Block");
    }

    {
        n=100;
        m=200;
        System.out.println("Non Static block");
    }

    static void disp1(){
        System.out.println("Value of var disp1 " + a);
        System.out.println("Value of var disp1 " + b);
    }
    void disp2(){
        System.out.println("Value of var disp2 " + n);
        System.out.println("Value of var disp2 " + m);
    }
}
public class Static2 {

    public static void main(String[] args) {
        
        Demo2.disp1();

        Demo2 d = new Demo2();

        d.disp2();
    }
    
}
