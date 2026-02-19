import java.util.Scanner;

public class UserInput{

    public static void main(String []args){
        Scanner scan=new Scanner(System.in);
        
        System.out.println("Enter your Name : ");
        String name=scan.next();
        // System.out.println("Your Name is "+name);
        
        System.out.println("Enter your Age : ");
        int age=scan.nextInt();
        // System.out.println("Your Age is "+age);
        
        System.out.println("Enter percentage in 10th : ");
        double per=scan.nextDouble();
        // System.out.println("Your 10th Percentage is "+per);
       
       
        System.out.println("Your Name is "+name);
        System.out.println("Your Age is "+age);
        System.out.println("Your 10th Percentage is "+per);
    
    }


}