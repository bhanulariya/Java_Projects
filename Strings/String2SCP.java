package Strings;

public class String2SCP {

    public static void main(String []args)
    {
        String s1 = "bhanu";
        String s2 = "bhanu";
        String s3 = new String("Lariya");
        String s4 = new String("Lariya");

        System.out.println(s1==s2);// true, because its reference or address same in String Constant pool in Heap memory
        System.out.println(s3==s4);// false, because its reference object or address different in heap memory
    }
    
}
