import java.util.Scanner;

public class Main {
    static Scanner convert = new Scanner(System.in);
    public static int fahrenheit(int temperature) {
        return (int) (temperature * 1.8 + 32);
    }
    public static int celsius(int temperature) {
        return (int) ((temperature - 32) * 5 / 9);
    }
    static boolean isRunning = true;
    public static void main(String[] args) {
        while (isRunning){
            System.out.println("------------------------------------");
            System.out.println("WELCOME TO THE TEMPERATURE CONVERTER");
            System.out.println("------------------------------------\n");

            System.out.println("To quit app enter 'q', to convert a temperature from Fahrenheit to Celsius enter 'C', to convert a temperature from Celsius to Fahrenheit enter 'F': " );
            String choice = convert.nextLine().toLowerCase();
            if (choice.equals("q")){
                System.out.println("----------------------------------------------------------");
                System.out.println("THANK YOU FOR USING THE TEMPERATURE CONVERTER APPLICATION!");
                System.out.println("----------------------------------------------------------");
                isRunning = false;
                break;
            }

            System.out.println("Now Enter Temperature you would like to convert: ");
            int temp = convert.nextInt();
            convert.nextLine();
            switch (choice) {
                case "f" -> System.out.println("Your temperature in fahrenheit is: " + fahrenheit(temp) + "°F");
                case "c" -> System.out.println("Your temperature in celsius is: " + celsius(temp) + "°C");
                default -> throw new IllegalStateException("Unexpected value: " + choice);
        }

        }

    }
}