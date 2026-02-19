public class EnhancedForLoop {
 
    public static void main(String [] args)
    {
        System.out.println("1D Array");

        int nums[] = {1,2,3,4};

        // Enhanced For Loop, also called For - each
        // 1D - Array

        for( int a : nums)
        {
            System.out.print(a+"  ");
        }

        System.out.println();
        System.out.println("2D Array");
        
        // 2D - Array

        int num[][] = new int[4][5];

        for (int a[] : num) 
        {

            for (int b : a) 
            {

                System.out.print(b+"  ");
            }

            System.out.println();

        }
        
    }
}
