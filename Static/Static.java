public class Static
{

    // 1.Static variable 
    // 2.Static Block 
    // 3.Static Main Method 
    // 4.Non-Static ( Instance ) 
    // 5.Non-Static 
    // 6.Non-Static Method
    
    static int age; // First execution

    static{ // Second Execution
        age = 18;
        System.out.println("Static block");
    }

    static void display()
    {
        System.out.println("Static Display method");
    }
    public static void main(String[] args) {

        //Third execution

        System.out.println("Static Main Method");
        display();
        
    }
}