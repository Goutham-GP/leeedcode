public class ConvertTemperature {

    public static void main(String[] args) {

        // Input temperature in Celsius
        double celsius = 36.50;

        double kelvin = celsius + 273.15;

        double fahrenheit = celsius * 1.80 + 32.00;

        double[] result = {kelvin, fahrenheit};

        System.out.println("Kelvin = " + result[0]);
        System.out.println("Fahrenheit = " + result[1]);
    }
}