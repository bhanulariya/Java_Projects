@FunctionalInterface
interface Car1
{
    void drive(int avg, int ts);
}

public class LambdaExp {
    public static void main(String args[])
    {
        // Car1 obj = new Car1() {
        //     public void drive(){
        //         System.out.println("Driving...");
        //     }
        // };

        // LAMBDA EXPRESSIONS
        
        // Car1 obj = () -> System.out.println("Driving...");      if there is no parameters
       
        // Car1 obj = a -> System.out.println("Driving...");       if there is one parameter without writing data type
        
        Car1 obj = (avg,ts) -> System.out.println("Driving... Avg: "+ avg + " : Total Speed: "+ts);   //if there is more than one parameters

        obj.drive(16,140);
    }    
}
