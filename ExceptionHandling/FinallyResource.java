package ExceptionHandling;
import java.util.*;
public class FinallyResource {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num = 0;
        // try with resource
        // try(Scanner sc = new Scanner(System.in)) 
        // {
        //      after try block complete resource closed without catch and finally block
        // }
        try
        {
            num = sc.nextInt();
        }
        // catch(InputMismatchException e)
        // {
        //     System.out.println("Enter a number");
        // }
        finally{
            sc.close();
            System.out.println("Resource Closed");
        }

        System.out.println(num);
        System.out.println("End");
    
    }
    
}
