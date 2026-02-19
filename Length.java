class Length{
    public static void main(String [] args)
    {
        // length is use for array, it is a property of array

        int nums[][]= {
            {2,3,4,5},
            {3,4,6,3},
            {5,3,63,3}
        };

        System.out.println(nums.length);
        System.out.println(nums[0].length);

        // length() is use for String, because length() is looks like a method and String is a class so length() is method of that class

        String name = "Bhanu";

        System.out.println(name.length());
        // 5
    }
}