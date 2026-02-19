public class Capcity {

    public static void main(String[]args)
    {
        StringBuffer sb = new StringBuffer(); // default capcity is 16 of StringBuffer or StringBuilder
        System.out.println(sb.capacity());
        sb.append("abcdefghijklmnop");
        System.out.println(sb.capacity());
        sb.append("aa");// if we add more than capcity then they apply (current capcity +1)*2 = 34 and so on..
        System.out.println(sb.capacity()); // how many character you can add
        System.out.println(sb.length()); // how many character are present 

        StringBuffer sb2 = new StringBuffer("Sachin"); // if we assigning when initialization they are add (no. of current char + 16)  = 22
        System.err.println(sb2.capacity()); // 22
        System.err.println(sb2.charAt(1)); // a
        // System.err.println(sb2.setCharAt(1, 'A');); error because this is void in built method
        sb2.setCharAt(1, 'A'); // SAchin
        System.out.println(sb2);

        StringBuffer sb3 = new StringBuffer(150); // if we add number in constructor, change the capacity from 16 to 150
        System.out.println(sb3.capacity());
        sb3.append("Java");
        sb3.trimToSize(); // it trim all unnecessary space
        System.out.println(sb3.capacity()); // 4
    }
    
}
