package Strings;

public class StringConcat {

    public static void main(String [] args)
    {

        // if we use "concat" method 
        String s1 = new String("Bhanu");

        s1 = s1.concat(" Lariya");  // if we use s1.concat()  then it create only object without any reference so we have to store this in a string variable

        System.out.println(s1);

        String s2 = "bhanu"; // its object created in scp
        String s3 = s2.concat(" lariya"); // its object created inn heap memory, because when we call any string method they create objects in heap memory only
        String s4 = new String("bhanu");
        s4 = s4.concat(" lariya");

        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println();

        // if we use "+" operator
        String str1 = "Bhanu ";
        String str2 = "Bhanu" + " Lariya";
        String str3 = "Bhanu" + " Lariya" + " Games";
        String str4 = str1 + str2;

        System.out.println(str1); // its create in string constant pool
        System.out.println(str2); // its create in scp
        System.out.println(str3); // its create in scp
        System.out.println(str4); // its create in heap memory because it operator use reference operands so it create in heap memory

        String a1 = "bhanu" + 45 + 54;
        String a2 = "bhanu";
        String a3 =56 + "bhanu";

        // a2 = a2.concat(55); this is not allowed
        a2 = a2.concat("55"); // this is allowed

        System.out.println(a1); // bhanu4554
        System.out.println(a2); // bhanu55
        System.out.println(a3); // 56bhanu
    }
    
}
