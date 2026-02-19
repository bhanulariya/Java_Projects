package Strings.Projects;

public class Pangram {

    public static void main(String [] args)
    {
        boolean flag = true;
        String str = "The Quick Brown Fox Jumps Over Lazy Dog";
        // String str = "abcdefghijklmnopqrstuvwxyz";

        str = str.replace(" ","");
        str = str.toLowerCase();

        char ch[] = str.toCharArray();

        int arr[] = new int[26];

        for(int i=0;i<ch.length;i++)
        {
            arr[ch[i]-97]++;
        }

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0)
            {
                System.out.println("It is not Pangram");
                flag=false;
            }
        }

        if(flag==true)
        {
            System.out.println("It is Pangram");
        }
        
    }
    
}
