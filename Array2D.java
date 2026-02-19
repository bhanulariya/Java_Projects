public class Array2D {

    public static void main(String [ ]args)
    {
        int a[][] = new int[4][3];

        for(int i =0;i<=3;i++)
        {
            for(int j=0;j<=2;j++)
            {
                System.out.print(a[i][j]+"  ");
            }
            System.out.println();
        }

        System.out.println();
        
        //  Another way 
        
        int b[][] = new int[2][];
        
        b[0] = new int[2];
        b[1] = new int[2];
        
        b[0][0] = 1;
        b[0][1] = 2;
        b[1][0] = 3;
        b[1][1] = 4;
        
        
        for(int i =0;i<=1;i++)
        {
            for(int j=0;j<=1;j++)
            {
                System.out.print(b[i][j]+"  ");
            }
            System.out.println();
        }
        
        System.out.println();

        //  Another way
        
        int c[][] = {
                        {5,2},
                        {5,6},
                        {8,5}

                    };
        
        
        for(int i =0;i<=2;i++)
        {
            for(int j=0;j<=1;j++)
            {
                System.out.print(c[i][j]+"  ");
            }
            System.out.println();
        }
        
    }
    
}
