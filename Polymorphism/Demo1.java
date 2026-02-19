class AeroPlane1
{
    void takeoff()
    {
        System.out.println("Aeroplane taking off");
    }
    void fly()
    {
        System.out.println("Aeroplane flying");
    }

}
class CargoPlane1 extends AeroPlane1
{
    @Override
    void takeoff()
    {
        System.out.println("CargoPlane requires larger size runway");
    }
    @Override
    void fly()
    {
        System.out.println("CargoPlane flies at lower height");
    }

}
class PassengerPlane1 extends AeroPlane1
{
    @Override
    void takeoff()
    {
        System.out.println("PassengerPlane requires medium size runway");

    }
    @Override
    void fly()
    {
        System.out.println("PassengerPlane flies at medium height");
    }
    
}
class FighterPlane1 extends AeroPlane1
{
    @Override
    void takeoff()
    {
        System.out.println("FighterPlane requires lowest size runway");

    }
    @Override
    void fly()
    {
        System.out.println("FighterPlane flies at high height");
    }
    
}

class Airport1
{
    void poly(AeroPlane1 ref)
    {
        ref.takeoff();
        ref.fly();
        System.out.println("--------------------------");
    }
}
public class Demo1
{
    public static void main(String[] args) {
        
        CargoPlane1 cp = new CargoPlane1();
        
        AeroPlane1 cp1 = new CargoPlane1();

        cp1.takeoff();
        cp1.fly();

        PassengerPlane1 pp = new PassengerPlane1();
        FighterPlane1 fp = new FighterPlane1();
        Airport1 a = new Airport1();

        a.poly(cp);
        a.poly(pp);
        a.poly(fp);

        // ref = cp;
        // ref.takeoff();
        // ref.fly();
        // System.out.println("---------------------------------");
        // ref = pp;
        // ref.takeoff();
        // ref.fly();
    }
}