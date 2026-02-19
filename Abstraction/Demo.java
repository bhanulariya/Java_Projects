abstract class AeroPlane1
{
    abstract void takeoff();
    
    abstract void fly();

    void landing()
    {
        System.out.println("Aeroplane is landing...");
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
    void alert()
    {
        System.out.println("Alert...");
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
public class Demo
{
    public static void main(String[] args) {
        
        AeroPlane1 ref = new CargoPlane1();
        ref.takeoff();
        ref.fly();
        ref.landing();
        // ref.alert();  cant access child specialized method because of parent type reference
        ((CargoPlane1)ref).alert(); // if we can use down casting or convert the type of reference to child

        AeroPlane1 ref1 = new PassengerPlane1();
        ref1.takeoff();
        ref1.fly();
        ref1.landing();

        AeroPlane1 ref2 = new FighterPlane1();
        ref2.takeoff();
        ref2.fly();
        ref2.landing();

        // AeroPlane1 ref3 = new AeroPlane1();  because it is an abstract class we cant create obj
        
    }
}