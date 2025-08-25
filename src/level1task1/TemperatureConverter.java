package level1task1;

import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter temperature value: ");
        double temp = sc.nextDouble();

        System.out.print("Enter unit (C for Celsius, F for Fahrenheit): ");
        char unit = sc.next().charAt(0);

        double convertedTemp;
        System.out.println("-----------------------------");

        if (unit == 'C' || unit == 'c') {
            convertedTemp = (temp * 9/5) + 32;  // Celsius → Fahrenheit
            System.out.println(temp + "°C = " + convertedTemp + "°F");
        } else if (unit == 'F' || unit == 'f') {
            convertedTemp = (temp - 32) * 5/9;  // Fahrenheit → Celsius
            System.out.println(temp + "°F = " + convertedTemp + "°C");
        } else {
            System.out.println("Invalid unit entered! Please enter C or F.");
        }

        sc.close();
    }
}

