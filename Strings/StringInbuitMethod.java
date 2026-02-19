package Strings;

public class StringInbuitMethod {

    public static void main(String []args)
    {
        String s1 = "Bhanu Lariya";

        System.out.println(s1.charAt(4));
        System.out.println(s1.indexOf("L"));
        System.out.println(s1.toUpperCase());
        System.out.println(s1.toLowerCase());
        System.out.println(s1.lastIndexOf("a"));
        System.out.println(s1.length());
        System.out.println(s1.substring(6,12));
        System.out.println(s1.concat(" Master"));
        System.out.println(s1.equals(s1));
        System.out.println(s1.equalsIgnoreCase(s1));

    }
    
}
