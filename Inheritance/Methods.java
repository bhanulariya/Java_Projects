class AeroPlane
{
    void takeoff() // Inherited Method
    {
        System.out.println("Aeroplane is taking off");
    }

    void fly() // Overridden Method
    {
        System.out.println("Aeroplane is flying");
    }

}
class CargoPlane extends AeroPlane
{
    void fly() // Overriding Method
    {
        System.out.println("Cargoplane is fly at lower height");
    }

    void carryGoods() // Specialized Method
    {
        System.out.println("Cargoplane carries goods");
    }
    
}
class PassengerPlane extends AeroPlane
{
    void fly() // Overriding Method
    {
        System.out.println("Passengerplane is fly at medium height");
    }

    void carryPassengers() // Specialized Method
    {
        System.out.println("Passengerplane carries Passengers");
    }
    
}
public class Methods {

    public static void main(String[]args)
    {
        CargoPlane cp = new CargoPlane();
        cp.takeoff();
        cp.fly();
        cp.carryGoods();

        PassengerPlane pp = new PassengerPlane();
        pp.takeoff();
        pp.fly();
        pp.carryPassengers();
    }
    
}
