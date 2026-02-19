@FunctionalInterface
interface Car
{
    void drive();
}


public class InnerAnonymous {
    public static void main(String args[])
    {
       
        Car obj1 = new Car() {
            // Anonymous Inner Class
            public void drive()
            {
                System.out.println("Driving... Scorpio");
            }
        };
     
        obj1.drive();
    }    
}
