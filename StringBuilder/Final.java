public class Final
{
    public static void main(String []args)
    {
        // final int a = 12;
        // a = 13; error because a is final or constant
        // System.out.println(a);

        final StringBuffer sb = new StringBuffer("Virat");
        sb.append("Kohli");
        // sb = new StringBuffer("Sachin"); error because sb is now final or constant variable

        System.out.println(sb);
    }
}