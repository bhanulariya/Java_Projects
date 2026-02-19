package ExceptionHandling;

public class ExceptionMulti {
    public static void main(String args[])
    {
        int num1 =6;
        int num2=3;
        int result =0;
        int values[]={4,5,9,8};
        try
        {
            result = num1 / num2;
            System.out.println(values[5]);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Cannot Divide by Zero");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(values[values.length-1]);
            System.out.println("Array out of bond");
        }
        catch(Exception e)
        {
            System.out.println("Something Went Wrong...");
        }

        System.out.println(result);
        System.out.println("End");
    }
}
