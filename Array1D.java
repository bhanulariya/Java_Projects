public class Array1D {
    
    public static void main(String [] args)
    {
        int nums[] = {1,2,3,5};

        for(int i = 0 ; i<= 3; i++)
        {
            System.out.println(nums[i]);
        }
        
        System.out.println();
        String names[] = {"Bhanu","Sachin","Rohit","Ram"};

        for(int i = 0 ; i<= 3; i++)
        {
            System.out.println(names[i]);
        }

        System.out.println();
        int nums2[] = new int[4];
        nums2[0]=1;
        nums2[1]=2;
        nums2[2]=3;
        nums2[3]=4;

        for(int i = 0 ; i<= 3; i++)
        {
            System.out.println(nums2[i]);
        }
    }
}
