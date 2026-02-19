package Strings;

public class String1 {

    public static void main (String [ ]args)
    {
        // Immutable String, in heap memory if we are concat then create new object in heap but the same object value not change

        String brand = "Bhanu";
        System.out.println(brand);
        brand.concat(" Lariya");
        System.out.println(brand);


        // Mutable String, in heap memory same object value change
        
        StringBuilder brand1 = new StringBuilder("Bhanu");
        System.out.println(brand1);
        brand1.append(" Lariya");
        System.out.println(brand1);            

    }
    
}
