package Strings;



class StringEqual
{
    public static void main(String[] args) {
        

        // There are following types of comparing string , 
        // "==" - it is use for compare reference or object
        // "equals() or equalsIgnoreCase()" - it is use for comparing object or reference value.

        String s1 = "Bhanu";
        String s3 = "BHANU";
        String s2 = new String("Bhanu");

        System.out.println(s1==s2); // output is false, because its reference is different, s1 initialize in scp in heap memory, s2 initialize in heap memory
        System.out.println(s1.equals(s2)); // output is true, its compare values
        System.out.println(s1==s3); // false, because of case sensitive and its compare reference not value
        System.out.println(s1.equals(s3)); // false, because of case sensitive and its compare value not reference 
        System.out.println(s1.equalsIgnoreCase(s3)); // true, its compare value not reference or object by ignoring case sensitive


    }
}