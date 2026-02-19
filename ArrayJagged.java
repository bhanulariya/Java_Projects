public class ArrayJagged {
    
    public static void main(String[] args) {
        
        int b[][] = {
                        {5,4,4,8},
                        {6,4,2},
                        {5,7},
                        {5,4,2,5}
        };
        
        int c[][] = new int[3][];

        c[0] = new int[4];
        c[1] = new int[2];
        c[2] = new int[4];
        
        for(int i =0;i<b.length;i++)
        {
            for(int j=0;j<b[i].length;j++)
            {
                System.out.print(b[i][j]+"  ");
            }
            System.out.println();
        }

        System.out.println();

        // other method
        
        for(int i =0;i<c.length;i++)
        {
            for(int j=0;j<c[i].length;j++)
            {
                System.out.print(c[i][j]+"  ");
            }
            System.out.println();
        }
    }
}
