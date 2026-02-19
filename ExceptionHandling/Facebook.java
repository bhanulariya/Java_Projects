package ExceptionHandling;
import java.util.Scanner;
class MyException extends Exception{

}

class FBLogin{
    String s1 = "bhanu1272";
    int pass1 = 2004;
    String s2;
    int pass2;

    void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your username: ");
        s2 = sc.next();
        System.out.println("Enter your password: ");
        pass2  = sc.nextInt();
    }
    void validation() throws Exception
    {
        if((s1.equals(s2)) && (pass1==pass2))
        {
            System.out.println("Welcome to your account");
        }
        else
        {
            MyException ME = new MyException();
            throw ME;
        }
    }
}

class FBCheck{
    void checking()
    {
        FBLogin FBL = new FBLogin();
        FBL.input();
        try{
            FBL.validation();
        }
        catch(Exception e)
        {
            System.out.println("------------------------");
            System.out.println("Its your last chance...!");
            System.out.println("------------------------");
            FBL.input();
            try{
                FBL.validation();
            }
            catch(Exception se)
            {
                System.out.println("This is not your account");
            }
        }
    }
}

public class Facebook{
    public static void main(String args[])
    {
        FBCheck fb = new FBCheck();
        fb.checking();
    }
}