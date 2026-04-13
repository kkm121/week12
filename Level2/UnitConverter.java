public class UnitConverter {
    
    public static double kmToMiles(double km) {
        return km * 0.621371;
    }
    
    public static double milesToKm(double miles) {
        return miles * 1.60934;
    }
    
    public static double metersToFeet(double meters) {
        return meters * 3.28084;
    }
    
    public static double feetToMeters(double feet) {
        return feet * 0.3048;
    }
    
    public static double celsiusToFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32.0;
    }
    
    public static double fahrenheitToCelsius(double f) {
        return (f - 32.0) * 5.0 / 9.0;
    }
    
    public static double poundsToKilograms(double lbs) {
        return lbs * 0.453592;
    }
    
    public static double kilogramsToPounds(double kg) {
        return kg * 2.20462;
    }
    
    public static double gallonsToLiters(double gallons) {
        return gallons * 3.78541;
    }
    
    public static double litersToGallons(double liters) {
        return liters * 0.264172;
    }

    public static void main(String[] args) {
        System.out.println("10 km in miles: " + kmToMiles(10));
        System.out.println("10 miles in km: " + milesToKm(10));
        System.out.println("10 meters in feet: " + metersToFeet(10));
        System.out.println("10 feet in meters: " + feetToMeters(10));
        System.out.println("0 Celsius in Fahrenheit: " + celsiusToFahrenheit(0));
        System.out.println("32 Fahrenheit in Celsius: " + fahrenheitToCelsius(32));
        System.out.println("10 lbs in kg: " + poundsToKilograms(10));
        System.out.println("10 kg in lbs: " + kilogramsToPounds(10));
        System.out.println("10 gallons in liters: " + gallonsToLiters(10));
        System.out.println("10 liters in gallons: " + litersToGallons(10));
    }
}
