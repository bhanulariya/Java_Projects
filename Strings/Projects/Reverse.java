package Strings.Projects;

public class Reverse {

    public static void main(String [] args)
    {
        // Case 1 : Bhanu : unahB
        String str = "Bhanu";
        int length = str.length();
        String str1 = "";

        for(int i=length-1;i>=0;i--)
        {
            str1 = str1 + str.charAt(i);
        }
        System.out.println("Before reversing : "+str);
        System.out.println("After reversing : "+str1);

        // Case 2 : Bhanu Lariya : lariya Bhanu
        String str2 = "Bhanu Lariya";
        String str3 = "";
        String Sarr[] = str2.split(" ");

        for(int i=Sarr.length-1;i>=0;i--)
        {
            str3 = str3 + Sarr[i] + " ";
        }
        System.out.println("Before reversing : "+str2);
        System.out.println("After reversing : "+str3);

        // Case 3 : Bhanu Lariya : ayiraL unahB

        String a = "Engineer Bhanu Lariya";
        String a1 = "";
        String a2[] = a.split(" ");

        for (String elem : a2) {
            
            for(int i=elem.length()-1;i>=0;i--)
            {
                a1 = a1 + elem.charAt(i);
            }
            a1 = a1 + " ";
        }
        System.out.println(a1);
    }
    
}
