class Calcu
{
    int add(int num[])
    {
        int result=0;

        for (int i : num) {
            result+=i;
        }

        return result;

    }
}

public class AnonymousArray {

    public static void main(String []args)
    {
        int result=0;

        // int nums[] = {5,3,6,3,2};

        Calcu a = new Calcu();
        
        // if we have to use array only once a time then use ANOYMOUS array

        result = a.add(new int[]{3,5,3,6});

        System.out.println(result);


    }
    
}
