import java.util.Scanner;

class Farmer{
    int pa;
    float td;
    static float ri;
    float si;

    static{
        ri = 8.5f;
    }

    void input()
    {
        Scanner scan = new Scanner(System.in);
        System.out.print("Please enter amount you want : ");
        pa=scan.nextInt();
        System.out.print("Please enter time duration in year : ");
        td = scan.nextFloat();
    }

    void compute(){

        si = (pa*td*ri)/100f;

    }

    void dis()
    {
        System.out.println("Simple Interest is : "+si);
    }

}

public class FarmerLoan {

    public static void main(String[]args)
    {
        Farmer f1=new Farmer();
        f1.input();
        f1.compute();
        f1.dis();
        Farmer f2=new Farmer();
        f2.input();
        f2.compute();
        f2.dis();
    }

    
}
