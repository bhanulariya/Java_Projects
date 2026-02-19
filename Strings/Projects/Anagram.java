package Strings.Projects;

import java.util.Arrays;

public class Anagram {

    public static void main(String []args)
    {
        String str1 = "School Master";
        String str2 = "The Classroom";

        // to remove space if space is available
        str1 = str1.replace(" ","");
        str2 = str2.replace(" ","");

        // to convert lower case if it is capitalize
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // create characters array
        char []arr1 = str1.toCharArray();
        char []arr2 = str2.toCharArray();

        // sort characters
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(Arrays.equals(arr1, arr2))
        {
            System.out.println("It is an Anagram");
        }
        else
        {
            System.out.println("It is not an Anagram");
        }
    }
    
}
