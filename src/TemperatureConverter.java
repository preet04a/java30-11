public class TemperatureConverter {

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0/5) + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0/9;
    }

    public static double celsiusToKelvin(double celsius) {
        return (celsius + 273.15);
    }

    public static double kelvinToCelsius(double kelvin) {
        return (kelvin - 273.15);
    }

    public static double celsiusToFahrenheit(int celsius) {
        return (celsius * 9.0/5) + 32;
    }

    public static double fahrenheitToCelsius(int fahrenheit) {
        return (fahrenheit - 32) * 5.0/9;
    }

    public static double celsiusToKelvin(int celsius) {
        return (celsius + 273.15);
    }

    public static double kelvinToCelsius(int kelvin) {
        return (kelvin - 273.15);
    }

    public static void main(String[] args) {

        System.out.println("C to F: " + TemperatureConverter.celsiusToFahrenheit(25));
        System.out.println("F to C: " + TemperatureConverter.fahrenheitToCelsius(34));
        System.out.println("C to K: " + TemperatureConverter.celsiusToKelvin(12));
        System.out.println("K to C: " + TemperatureConverter.kelvinToCelsius(5));
    }
}
