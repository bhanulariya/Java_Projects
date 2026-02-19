@FunctionalInterface
interface Computer
{
    void compileCode();
}

class Laptop implements Computer
{
    public void compileCode()
    {
        System.out.println("Got 5 error");
    }
}

class Desktop implements Computer
{
    public void compileCode()
    {
        System.out.println("Got 5 error, faster");
    }
}

class Developerr
{
    void buildApp(Computer obj)
    {
        System.out.println("Building App...");
        obj.compileCode();
    }
}



public class Developer {

    public static void main(String args [])
    {

        Developerr dev = new Developerr();

        Computer desk = new Desktop();
        Computer lap = new Laptop();

        dev.buildApp(lap);
        dev.buildApp(desk);

    }
    
}
