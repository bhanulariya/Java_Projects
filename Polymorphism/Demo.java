class AeroPlane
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
class CargoPlane extends AeroPlane
{
    void takeoff()
    {
        System.out.println("CargoPlane requires larger size runway");
    }
    void fly()
    {
        System.out.println("CargoPlane flies at lower height");
    }

}
class PassengerPlane extends AeroPlane
{
    void takeoff()
    {
        System.out.println("PassengerPlane requires medium size runway");

    }
    void fly()
    {
        System.out.println("PassengerPlane flies at medium height");
    }
    
}
public class Demo
{
    public static void main(String[] args) {
        
        CargoPlane cp = new CargoPlane();
        PassengerPlane pp = new PassengerPlane();
        AeroPlane ref;
        ref = cp;
        ref.takeoff();
        ref.fly();
        System.out.println("---------------------------------");
        ref = pp;
        ref.takeoff();
        ref.fly();
    }
}