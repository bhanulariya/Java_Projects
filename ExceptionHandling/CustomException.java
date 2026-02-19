package ExceptionHandling;

// Custom Exception and throw Keyword

class MyException extends Exception
{
    public MyException(){}

    public MyException(String msg)
    {
        super(msg);
    }
}

public class CustomException {
    public static void main(String args [])
    {
        int num1 = 8;
        int num2 = -2;
        int result = 0;
        try
        {
            if(num2 <0)
            {
                // Exception e = new ArithmeticException("Negative Number");
                Exception e = new MyException("Negative Number");
                throw e;
            }
            else
            {
                result = num1 / num2;
                System.out.println(result);
            }
        }
        catch(Exception e)
        {
            System.out.println("Enter a valid number " + e);

        }
    }
    
}
